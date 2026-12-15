package uz.pdp.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.request.MaterialRequest;
import uz.pdp.service.MaterialService;

@RestController
@RequestMapping("/api/materials")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService materialService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> uploadMaterial(
            @RequestPart("data") MaterialRequest request,
            @RequestPart("file") MultipartFile file) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(materialService.uploadMaterial(request, file));
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<?> getGroupMaterials(
            @PathVariable Long groupId) {
        return ResponseEntity.ok(
                materialService.getByGroup(groupId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterial(
            @PathVariable Long id) {
        materialService.deleteMaterial(id);
        return ResponseEntity.noContent().build();
    }
}
