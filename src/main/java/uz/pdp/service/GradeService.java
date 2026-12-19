package uz.pdp.service;

import uz.pdp.dto.request.GradeRequest;
import uz.pdp.dto.request.GradeUpdateRequest;
import uz.pdp.dto.response.GradeResponse;

import java.util.List;

public interface GradeService {

    GradeResponse createGrade(GradeRequest request);

    List<GradeResponse> getByStudent(Long studentId);

    Double calculateAverage(Long studentId);

    GradeResponse updateGrade(Long id, GradeUpdateRequest request);

    void deleteGrade(Long id);
}
