package com.satyanand.collegems.dto.subject;

import com.satyanand.collegems.dto.professor.ProfessorResponseDTO;
import com.satyanand.collegems.dto.student.StudentResponseDTO;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubjectDetailedResponseDTO {
    private Long id;

    private String title;

    private ProfessorResponseDTO professorName;

    private List<StudentResponseDTO> students;
}
