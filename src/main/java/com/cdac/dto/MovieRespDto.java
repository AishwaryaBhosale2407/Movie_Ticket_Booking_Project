package com.cdac.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRespDto {
    private Long movieId;
    private String title;
    private String genre;
    private String language;
    private String duration;
}
