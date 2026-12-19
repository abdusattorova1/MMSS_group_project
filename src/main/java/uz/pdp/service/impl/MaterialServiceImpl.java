package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.request.MaterialRequest;
import uz.pdp.dto.response.MaterialResponse;
import uz.pdp.entity.Group;
import uz.pdp.entity.Material;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.MaterialMapper;
import uz.pdp.repository.GroupRepository;
import uz.pdp.repository.MaterialRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.FileStorageService;
import uz.pdp.service.MaterialService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MaterialServiceImpl implements MaterialService {

    private static final String FOLDER = "materials";

    private final MaterialRepository materialRepository;
    private final GroupRepository groupRepository;
    private final MaterialMapper materialMapper;
    private final FileStorageService fileStorageService;
    private final AccessGuard accessGuard;

    @Override
    public MaterialResponse uploadMaterial(MaterialRequest request, MultipartFile file) {
        Group group = findGroup(request.getGroupId());
        accessGuard.requireGroupStaff(group);

        FileStorageService.StoredFile stored = fileStorageService.store(file, FOLDER);
        try {
            Material material = Material.builder()
                    .title(request.getTitle().trim())
                    .description(request.getDescription())
                    .fileName(stored.originalName())
                    .storedName(stored.storedName())
                    .contentType(stored.contentType())
                    .fileSize(stored.size())
                    .group(group)
                    .teacher(accessGuard.currentUserRef())
                    .build();
            return materialMapper.toResponse(materialRepository.saveAndFlush(material));
        } catch (RuntimeException e) {
            fileStorageService.delete(FOLDER, stored.storedName());
            throw e;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaterialResponse> getByGroup(Long groupId) {
        accessGuard.requireGroupAccess(findGroup(groupId));
        return materialRepository.findByGroupIdOrderByCreatedAtDesc(groupId)
                .stream().map(materialMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public FileStorageService.FileContent download(Long materialId) {
        Material material = findMaterial(materialId);
        accessGuard.requireGroupAccess(material.getGroup());
        return fileStorageService.load(FOLDER, material.getStoredName(), material.getFileName());
    }

    @Override
    public void deleteMaterial(Long id) {
        Material material = findMaterial(id);
        accessGuard.requireGroupStaff(material.getGroup());
        String storedName = material.getStoredName();
        materialRepository.delete(material);
        materialRepository.flush();
        fileStorageService.delete(FOLDER, storedName);
    }

    private Material findMaterial(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Material not found: " + id));
    }

    private Group findGroup(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + id));
    }
}
