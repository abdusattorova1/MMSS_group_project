package uz.pdp.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * multipart/form-data maydonlari. Fayl ixtiyoriy "file" qismi sifatida yuboriladi;
 * kamida javob matni yoki fayl bo'lishi kerak. O'quvchi tokendan aniqlanadi.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionRequest {

    @NotNull
    private Long assignmentId;

    @Size(max = 4000)
    private String answer;
}
