package com.satyanand.collegems.dto.student;

import com.satyanand.collegems.dto.admissionrecord.AdmissionResponseDTO;
import com.satyanand.collegems.dto.professor.ProfessorResponseDTO;
import com.satyanand.collegems.dto.subject.SubjectResponseDTO;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentDetailedResponseDTO {
    private Long id;
    private String name;
    private String email;
    private List<ProfessorResponseDTO> professors;
    private List<SubjectResponseDTO> subjects;
    private AdmissionResponseDTO admissionResponse;
}
