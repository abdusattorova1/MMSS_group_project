package uz.pdp.service;

import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.request.SubmissionRequest;
import uz.pdp.dto.response.SubmissionResponse;

import java.util.List;

public interface SubmissionService {

    SubmissionResponse submitAssignment(SubmissionRequest request, MultipartFile file);

    List<SubmissionResponse> getByAssignment(Long assignmentId);

    List<SubmissionResponse> getByStudent(Long studentId);

    FileStorageService.FileContent download(Long submissionId);
}
