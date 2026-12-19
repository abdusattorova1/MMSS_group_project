package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.MaterialResponse;
import uz.pdp.entity.Material;

@Component
public class MaterialMapper {

    public MaterialResponse toResponse(Material material) {
        return MaterialResponse.builder()
                .id(material.getId())
                .title(material.getTitle())
                .description(material.getDescription())
                .fileName(material.getFileName())
                .fileUrl("/api/materials/" + material.getId() + "/download")
                .contentType(material.getContentType())
                .fileSize(material.getFileSize())
                .groupId(material.getGroup().getId())
                .groupName(material.getGroup().getName())
                .teacherId(material.getTeacher().getId())
                .teacherName(material.getTeacher().getFullName())
                .uploadedAt(material.getCreatedAt())
                .build();
    }
}
