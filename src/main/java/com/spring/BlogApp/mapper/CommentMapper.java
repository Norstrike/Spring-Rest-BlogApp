package com.spring.BlogApp.mapper;

import com.spring.BlogApp.dto.CommentRequestDTO;
import com.spring.BlogApp.dto.CommentResponseDTO;
import com.spring.BlogApp.model.Comment;
import com.spring.BlogApp.model.Post;
import com.spring.BlogApp.model.Users;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CommentMapper {


    public static Comment toCommentEntity(CommentRequestDTO commentRequestDTO, Users user, Post post) {
        return Comment.builder()
                .content(commentRequestDTO.getContent())
                .user(user)
                .post(post)
                .build();
    }

    public static CommentResponseDTO  toCommentResponseDTO(Comment comment) {
        return CommentResponseDTO.builder()
                .commentId(comment.getCommentId())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .updatedAt(comment.getUpdatedAt())
                .build();
    }
}
