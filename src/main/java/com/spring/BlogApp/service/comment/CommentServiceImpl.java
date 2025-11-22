package com.spring.BlogApp.service.comment;

import com.spring.BlogApp.dto.CommentRequestDTO;
import com.spring.BlogApp.dto.CommentResponseDTO;
import com.spring.BlogApp.exception.CommentException;
import com.spring.BlogApp.mapper.CommentMapper;
import com.spring.BlogApp.model.Comment;
import com.spring.BlogApp.model.Post;
import com.spring.BlogApp.model.Users;
import com.spring.BlogApp.repository.CommentRepository;
import com.spring.BlogApp.repository.PostRepository;
import com.spring.BlogApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CommentServiceImpl implements ICommentService {

    private final UserRepository userRepository;

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    public CommentServiceImpl(UserRepository userRepository, PostRepository postRepository, CommentRepository commentRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }

    @Override
    public CommentResponseDTO createComment(CommentRequestDTO commentRequestDTO) {
        try {
            Users user = userRepository.getReferenceById(commentRequestDTO.getUserId());
            Post post = postRepository.getReferenceById(commentRequestDTO.getPostId());

            Comment comment = CommentMapper.toCommentEntity(commentRequestDTO, user, post);
            Comment commentEntity = commentRepository.save(comment);

            return CommentMapper.toCommentResponseDTO(commentEntity);
        } catch (DataAccessException exception) {
            log.error("Error occurred while creating comment: {}", exception.getMessage());
            throw new CommentException("Failed to create comment. Please try again later.");
        }
    }
}
