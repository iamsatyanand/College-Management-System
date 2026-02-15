package com.satyanand.collegems.dto.professor;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfessorResponseDTO {

    private Long id;
    private String name;
    private String title;
}
