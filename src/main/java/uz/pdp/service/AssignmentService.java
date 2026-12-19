package uz.pdp.service;

import uz.pdp.dto.request.AssignmentRequest;
import uz.pdp.dto.response.AssignmentResponse;

import java.util.List;

public interface AssignmentService {

    AssignmentResponse createAssignment(AssignmentRequest request);

    AssignmentResponse getAssignmentById(Long id);

    List<AssignmentResponse> getByGroup(Long groupId);

    AssignmentResponse updateAssignment(Long id, AssignmentRequest request);

    void deleteAssignment(Long id);
}
