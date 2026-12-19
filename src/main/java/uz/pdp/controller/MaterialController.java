package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.request.MaterialRequest;
import uz.pdp.dto.response.MaterialResponse;
import uz.pdp.service.MaterialService;

import java.util.List;

@RestController
@RequestMapping("/api/materials")
@RequiredArgsConstructor
@Tag(name = "Materials")
public class MaterialController {

    private final MaterialService materialService;

    @Operation(summary = "Material yuklash: multipart/form-data (title, description, groupId, file)")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<MaterialResponse> upload(
            @Valid @ModelAttribute MaterialRequest request,
            @RequestPart("file") MultipartFile file) {
        return ApiResponse.success("Material uploaded", materialService.uploadMaterial(request, file));
    }

    @GetMapping("/group/{groupId}")
    public ApiResponse<List<MaterialResponse>> byGroup(@PathVariable Long groupId) {
        return ApiResponse.success(materialService.getByGroup(groupId));
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        return SubmissionController.fileResponse(materialService.download(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        materialService.deleteMaterial(id);
    }
}
