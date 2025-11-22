package com.spring.BlogApp.service.comment;

import com.spring.BlogApp.dto.CommentRequestDTO;
import com.spring.BlogApp.dto.CommentResponseDTO;

public interface ICommentService {

    CommentResponseDTO createComment(CommentRequestDTO commentRequestDTO);
}
