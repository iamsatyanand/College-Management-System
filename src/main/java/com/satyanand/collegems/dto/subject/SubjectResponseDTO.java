package com.satyanand.collegems.dto.subject;

import com.satyanand.collegems.dto.professor.ProfessorResponseDTO;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubjectResponseDTO {
    private Long id;
    private String title;
    ProfessorResponseDTO professor;
}
