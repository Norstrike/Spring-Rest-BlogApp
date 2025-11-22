package com.spring.BlogApp.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.BlogApp.model.Comment;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostResponseDTO {

    private int postId;

    private String title;

    private String content;

    private String imageUrl;

    private int userId;

    private int categoryId;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Set<CommentResponseDTO> comments;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
