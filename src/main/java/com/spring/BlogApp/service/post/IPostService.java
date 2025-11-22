package com.spring.BlogApp.service.post;

import com.spring.BlogApp.dto.PostRequestDTO;
import com.spring.BlogApp.dto.PostResponseDTO;
import com.spring.BlogApp.model.PostResponseModel;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IPostService {
    PostResponseDTO createPost(PostRequestDTO postRequestDTO, MultipartFile multipartFile);
    List<PostResponseDTO> getPostByUser(int userId);
    List<PostResponseDTO> getPostByCategory(int categoryId);
    PostResponseDTO getPostById(int postId);
    PostResponseModel getAllPosts(int pageNo, int pageSize, String sortBy, String sortDir);
    void deletePostById(int postId);
}
