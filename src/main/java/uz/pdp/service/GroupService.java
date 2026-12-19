package uz.pdp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import uz.pdp.dto.request.GroupRequest;
import uz.pdp.dto.response.GroupResponse;

import java.util.List;

public interface GroupService {

    GroupResponse createGroup(GroupRequest request);

    Page<GroupResponse> getAllGroups(String name, Long courseId, Long teacherId,
                                     Boolean active, Pageable pageable);

    /** Joriy foydalanuvchining guruhlari (ustoz: o'zi o'qitadigan, o'quvchi: yozilgan, admin: hammasi). */
    List<GroupResponse> getMyGroups();

    GroupResponse getGroupById(Long id);

    GroupResponse updateGroup(Long id, GroupRequest request);

    /** Guruhni faolsizlantiradi (soft delete). */
    void deleteGroup(Long id);
}
