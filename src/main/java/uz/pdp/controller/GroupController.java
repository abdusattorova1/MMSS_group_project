package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import org.springframework.data.domain.Pageable;
import uz.pdp.dto.request.GroupRequest;
import uz.pdp.dto.response.GroupResponse;
import uz.pdp.dto.response.PageResponse;
import uz.pdp.service.GroupService;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
@Tag(name = "Groups")
public class GroupController {

    private final GroupService groupService;

    @Operation(summary = "Guruh yaratish (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<GroupResponse> create(@Valid @RequestBody GroupRequest request) {
        return ApiResponse.success("Group created", groupService.createGroup(request));
    }

    @Operation(summary = "Guruhlar ro'yxati: sahifalash, saralash, filter (ADMIN, TEACHER)")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping
    public ApiResponse<PageResponse<GroupResponse>> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) Long teacherId,
            @RequestParam(required = false) Boolean active,
            Pageable pageable) {
        return ApiResponse.success(PageResponse.of(
                groupService.getAllGroups(name, courseId, teacherId, active, pageable)));
    }

    @Operation(summary = "Mening guruhlarim (TEACHER: o'zi dars beradigan, STUDENT: o'zi yozilgan)")
    @GetMapping("/my")
    public ApiResponse<List<GroupResponse>> myGroups() {
        return ApiResponse.success(groupService.getMyGroups());
    }

    @GetMapping("/{id}")
    public ApiResponse<GroupResponse> getById(@PathVariable Long id) {
        return ApiResponse.success(groupService.getGroupById(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<GroupResponse> update(@PathVariable Long id,
                                             @Valid @RequestBody GroupRequest request) {
        return ApiResponse.success("Group updated", groupService.updateGroup(id, request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        groupService.deleteGroup(id);
    }
}
