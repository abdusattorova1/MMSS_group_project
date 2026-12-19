package uz.pdp.service.impl;

import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.GroupRequest;
import uz.pdp.dto.response.GroupResponse;
import uz.pdp.entity.Course;
import uz.pdp.entity.Enrollment;
import uz.pdp.entity.Group;
import uz.pdp.entity.User;
import uz.pdp.enums.RoleName;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ConflictException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.GroupMapper;
import uz.pdp.repository.CourseRepository;
import uz.pdp.repository.EnrollmentRepository;
import uz.pdp.repository.GroupRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.GroupService;
import uz.pdp.util.QueryUtils;

import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final GroupMapper groupMapper;
    private final AccessGuard accessGuard;

    @Override
    public GroupResponse createGroup(GroupRequest request) {
        Course course = findActiveCourse(request.getCourseId());
        User teacher = findTeacher(request.getTeacherId());

        Group group = Group.builder()
                .name(request.getName().trim())
                .course(course)
                .teacher(teacher)
                .maxStudents(request.getMaxStudents())
                .schedule(request.getSchedule())
                .build();

        return groupMapper.toResponse(groupRepository.save(group), 0);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<GroupResponse> getAllGroups(String name, Long courseId, Long teacherId,
                                            Boolean active, Pageable pageable) {
        Specification<Group> spec = (root, query, cb) -> {
            // sahifalashli so'rovda N+1 bo'lmasligi uchun course va teacher'ni birga yuklaymiz
            if (!Long.class.equals(query.getResultType()) && !long.class.equals(query.getResultType())) {
                root.fetch("course", JoinType.INNER);
                root.fetch("teacher", JoinType.INNER);
            }
            List<Predicate> predicates = new ArrayList<>();
            if (QueryUtils.hasText(name)) {
                predicates.add(cb.like(cb.lower(root.get("name")), QueryUtils.contains(name), '\\'));
            }
            if (courseId != null) {
                predicates.add(cb.equal(root.get("course").get("id"), courseId));
            }
            if (teacherId != null) {
                predicates.add(cb.equal(root.get("teacher").get("id"), teacherId));
            }
            if (active != null) {
                predicates.add(cb.equal(root.get("active"), active));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<Group> page = groupRepository.findAll(spec, pageable);
        Map<Long, Long> counts = studentCounts(page.getContent());
        return page.map(g -> groupMapper.toResponse(g, counts.getOrDefault(g.getId(), 0L)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroupResponse> getMyGroups() {
        User current = accessGuard.currentUser();
        List<Group> groups;

        if (accessGuard.hasRole(current, RoleName.ADMIN)) {
            groups = groupRepository.findAll();
        } else if (accessGuard.hasRole(current, RoleName.TEACHER)) {
            groups = groupRepository.findByTeacherIdOrderByNameAsc(current.getId());
        } else {
            groups = enrollmentRepository.findByStudentIdAndActiveTrue(current.getId())
                    .stream().map(Enrollment::getGroup).toList();
        }

        Map<Long, Long> counts = studentCounts(groups);
        return groups.stream()
                .map(g -> groupMapper.toResponse(g, counts.getOrDefault(g.getId(), 0L)))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public GroupResponse getGroupById(Long id) {
        Group group = findGroup(id);
        accessGuard.requireGroupAccess(group);
        return groupMapper.toResponse(group, enrollmentRepository.countByGroupIdAndActiveTrue(id));
    }

    @Override
    public GroupResponse updateGroup(Long id, GroupRequest request) {
        Group group = findGroup(id);

        long current = enrollmentRepository.countByGroupIdAndActiveTrue(id);
        if (request.getMaxStudents() < current) {
            throw new ConflictException("maxStudents cannot be less than the current number of students ("
                    + current + ")");
        }

        group.setName(request.getName().trim());
        group.setCourse(findActiveCourse(request.getCourseId()));
        group.setTeacher(findTeacher(request.getTeacherId()));
        group.setMaxStudents(request.getMaxStudents());
        group.setSchedule(request.getSchedule());

        return groupMapper.toResponse(groupRepository.save(group), current);
    }

    @Override
    public void deleteGroup(Long id) {
        Group group = findGroup(id);
        group.setActive(false);
        groupRepository.save(group);
    }

    private Group findGroup(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + id));
    }

    private Course findActiveCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found: " + courseId));
        if (!course.isActive()) {
            throw new BadRequestException("Course is not active");
        }
        return course;
    }

    private User findTeacher(Long teacherId) {
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found: " + teacherId));
        if (!accessGuard.hasRole(teacher, RoleName.TEACHER)) {
            throw new BadRequestException("User " + teacherId + " is not a teacher");
        }
        return teacher;
    }

    private Map<Long, Long> studentCounts(List<Group> groups) {
        if (groups.isEmpty()) {
            return Map.of();
        }
        Map<Long, Long> result = new HashMap<>();
        List<Long> ids = groups.stream().map(Group::getId).toList();
        for (Object[] row : enrollmentRepository.countActiveByGroupIds(ids)) {
            result.put((Long) row[0], (Long) row[1]);
        }
        return result;
    }
}
