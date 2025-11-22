package com.spring.BlogApp.mapper;

import com.spring.BlogApp.dto.PostRequestDTO;
import com.spring.BlogApp.dto.PostResponseDTO;
import com.spring.BlogApp.model.Category;
import com.spring.BlogApp.model.Post;
import com.spring.BlogApp.model.PostResponseModel;
import com.spring.BlogApp.model.Users;
import lombok.experimental.UtilityClass;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class PostMapper {


    public static Post toPostEntity(PostRequestDTO postRequestDTO, Users user, Category category) {
        return Post.builder()
                .title(postRequestDTO.getTitle())
                .content(postRequestDTO.getContent())
                .users(user)
                .category(category)
                .build();
    }

    public static PostResponseDTO toPostResponseDTOWithoutComment(Post post) {
        return PostResponseDTO.builder()
                .postId(post.getPostId())
                .title(post.getTitle())
                .content(post.getContent())
                .imageUrl(post.getImageUrl())
                .userId(post.getUsers().getUserId())
                .categoryId(post.getCategory().getCategoryId())
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .build();
    }


    public static PostResponseDTO toPostResponseDTO(Post post) {
        return PostResponseDTO.builder()
                .postId(post.getPostId())
                .title(post.getTitle())
                .content(post.getContent())
                .imageUrl(post.getImageUrl())
                .userId(post.getUsers().getUserId())
                .categoryId(post.getCategory().getCategoryId())
                .comments(post.getCommentList()
                        .stream()
                        .map(CommentMapper::toCommentResponseDTO).collect(Collectors.toSet()))
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .build();
    }

    public static PostResponseModel toPostResponseModel(Page<Post> pagePost,
                                                        List<PostResponseDTO> postResponseDTOList) {
        return PostResponseModel.builder()
                .pageNo(pagePost.getNumber())
                .pageSize(pagePost.getSize())
                .totalElements(pagePost.getTotalElements())
                .totalPages(pagePost.getTotalPages())
                .lastPage(pagePost.isLast())
                .post(postResponseDTOList)
                .build();
    }
}
