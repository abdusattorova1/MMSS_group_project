package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.repository.CourseRepository;
import uz.pdp.edutrack.repository.GroupRepository;
import uz.pdp.edutrack.repository.PaymentRepository;
import uz.pdp.edutrack.repository.UserRepository;
import uz.pdp.edutrack.service.DashboardService;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository users;
    private final CourseRepository courses;
    private final GroupRepository groups;
    private final PaymentRepository payments;

    public DashboardServiceImpl(
            UserRepository users,
            CourseRepository courses,
            GroupRepository groups,
            PaymentRepository payments) {

        this.users = users;
        this.courses = courses;
        this.groups = groups;
        this.payments = payments;
    }

    @Override
    public Map<String, Object> getAdminSummary() {

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("usersCount", users.count());
        result.put("coursesCount", courses.count());
        result.put("groupsCount", groups.count());
        result.put("paymentsCount", payments.count());

        return result;
    }
}
