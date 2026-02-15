package com.satyanand.collegems.dto.admissionrecord;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdmissionRequestDTO {

    @NotNull(message = "Student ID cannot be null")
    private Long studentId;

    @NotNull(message = "Fees cannot be null")
    @Min(value = 0, message = "Fees must be a positive number")
    private Integer fees;
}
