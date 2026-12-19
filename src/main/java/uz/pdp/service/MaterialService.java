package uz.pdp.service;

import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.request.MaterialRequest;
import uz.pdp.dto.response.MaterialResponse;

import java.util.List;

public interface MaterialService {

    MaterialResponse uploadMaterial(MaterialRequest request, MultipartFile file);

    List<MaterialResponse> getByGroup(Long groupId);

    FileStorageService.FileContent download(Long materialId);

    void deleteMaterial(Long id);
}
