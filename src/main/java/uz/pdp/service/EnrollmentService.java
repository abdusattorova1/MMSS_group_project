package uz.pdp.service;

import uz.pdp.dto.request.EnrollmentRequest;
import uz.pdp.dto.response.EnrollmentResponse;

import java.util.List;

public interface EnrollmentService {

    EnrollmentResponse enrollStudent(EnrollmentRequest request);

    List<EnrollmentResponse> getStudentsByGroup(Long groupId);

    List<EnrollmentResponse> getGroupsByStudent(Long studentId);

    void removeStudent(Long id);
}
