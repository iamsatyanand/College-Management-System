package com.satyanand.collegems.dto.admissionrecord;

import com.satyanand.collegems.dto.student.StudentResponseDTO;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdmissionResponseDTO {
    private Long id;
    private Integer fees;
    private StudentResponseDTO student;
}
