package com.spring.BlogApp.controller.comment;

import com.spring.BlogApp.dto.CommentRequestDTO;
import com.spring.BlogApp.dto.CommentResponseDTO;
import com.spring.BlogApp.model.ResponseModel;
import com.spring.BlogApp.service.comment.ICommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class CommentController {

    private final ICommentService iCommentService;

    public CommentController(ICommentService iCommentService) {
        this.iCommentService = iCommentService;
    }

    @PostMapping("/comments")
    public ResponseEntity<ResponseModel> createComment(@RequestBody CommentRequestDTO commentRequestDTO) {
        CommentResponseDTO commentResponseDTO = iCommentService.createComment(commentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Comment created successfully")
                        .data(commentResponseDTO)
                        .build());

    }
}
