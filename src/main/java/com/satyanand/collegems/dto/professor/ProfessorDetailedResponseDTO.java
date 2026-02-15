package com.satyanand.collegems.dto.professor;

import com.satyanand.collegems.entity.Subject;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfessorDetailedResponseDTO {
    private Long id;
    private String name;
    private String title;
    private List<Subject> subjects;
    private List<String> students;
}
