package com.spring.BlogApp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentResponseDTO {

    private int commentId;

    private String content;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
