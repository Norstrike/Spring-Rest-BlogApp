package com.spring.BlogApp.controller.post;

import com.spring.BlogApp.dto.PostRequestDTO;
import com.spring.BlogApp.dto.PostResponseDTO;
import com.spring.BlogApp.model.PostResponseModel;
import com.spring.BlogApp.model.ResponseModel;
import com.spring.BlogApp.service.post.IPostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping()
public class PostController {

    private final IPostService iPostService;

    public PostController(IPostService iPostService) {
        this.iPostService = iPostService;
    }

    @PostMapping(value = "/posts", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResponseModel> createPost(@RequestPart("postRequestDTO") PostRequestDTO postRequestDTO,
                                                    @RequestPart("multipartFile") MultipartFile multipartFile) {
        PostResponseDTO postResponseDTO = iPostService.createPost(postRequestDTO, multipartFile);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Post created successfully")
                        .data(postResponseDTO)
                        .build());
    }

    @GetMapping("/users/{userId}/posts")
    public ResponseEntity<ResponseModel> getPostByUser(@PathVariable int userId) {
        List<PostResponseDTO> postByUser = iPostService.getPostByUser(userId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Posts retrieved successfully")
                        .data(postByUser)
                        .build());
    }

    @GetMapping("/category/{categoryId}/posts")
    public ResponseEntity<ResponseModel> getPostByCategory(@PathVariable int categoryId) {
        List<PostResponseDTO> postByUser = iPostService.getPostByCategory(categoryId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Posts retrieved successfully")
                        .data(postByUser)
                        .build());
    }

    @GetMapping("/posts/{postId}")
    public ResponseEntity<ResponseModel> getPostById(@PathVariable int postId) {
        PostResponseDTO postResponseDTO = iPostService.getPostById(postId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Post retrieved successfully")
                        .data(postResponseDTO)
                        .build());
    }

    @GetMapping("/posts")
    public ResponseEntity<ResponseModel> getAllPosts(@RequestParam(name = "pageNo", defaultValue = "0") int pageNo,
                                                     @RequestParam(name = "pageSize", defaultValue = "5") int pagesize,
                                                     @RequestParam(name= "sortBy", defaultValue = "user_id", required = false) String sortBy,
                                                     @RequestParam(name= "sortDir", defaultValue = "ASC", required = false) String sortDir) {
        PostResponseModel allPosts = iPostService.getAllPosts(pageNo, pagesize, sortBy, sortDir);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("All posts retrieved successfully")
                        .data(allPosts)
                        .build());
    }

    @PreAuthorize(value = "hasAuthority('ADMIN')")
    @DeleteMapping("/posts/{postId}")
    public ResponseEntity<ResponseModel> deletePostById(@PathVariable int postId) {
        iPostService.deletePostById(postId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Post deleted successfully")
                        .build());
    }
}
