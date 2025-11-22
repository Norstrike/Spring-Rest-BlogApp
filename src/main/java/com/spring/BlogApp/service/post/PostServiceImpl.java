package com.spring.BlogApp.service.post;

import com.spring.BlogApp.dto.PostRequestDTO;
import com.spring.BlogApp.dto.PostResponseDTO;
import com.spring.BlogApp.exception.CategoryException;
import com.spring.BlogApp.exception.PostException;
import com.spring.BlogApp.exception.UserException;
import com.spring.BlogApp.mapper.PostMapper;
import com.spring.BlogApp.model.Category;
import com.spring.BlogApp.model.Post;
import com.spring.BlogApp.model.PostResponseModel;
import com.spring.BlogApp.model.Users;
import com.spring.BlogApp.repository.CategoryRepository;
import com.spring.BlogApp.repository.PostRepository;
import com.spring.BlogApp.repository.UserRepository;
import com.spring.BlogApp.service.S3Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@Slf4j
public class PostServiceImpl implements IPostService {

    private final PostRepository postRepository;

    private final UserRepository userRepository;

    private final CategoryRepository categoryRepository;

    private final S3Service s3Service;

    public PostServiceImpl(PostRepository postRepository, UserRepository userRepository, CategoryRepository categoryRepository, S3Service s3Service) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.s3Service = s3Service;
    }

    @Override
    public PostResponseDTO createPost(PostRequestDTO postRequestDTO, MultipartFile multipartFile) {
        try {
            Users userReference = userRepository.getReferenceById(postRequestDTO.getUserId());
            Category categoryReference = categoryRepository.getReferenceById(postRequestDTO.getCategoryId());

            Post postEntity = PostMapper.toPostEntity(postRequestDTO, userReference, categoryReference);

            String imageUrl = s3Service.uploadImage(multipartFile);

            postEntity.setImageUrl(imageUrl);
            Post post = postRepository.save(postEntity);

            return PostMapper.toPostResponseDTOWithoutComment(post);
        } catch (DataAccessException exception) {
            log.error("Error occurred while creating post: {}", exception.getMessage());
            throw new PostException("Failed to create post due to database error.");
        } catch (RuntimeException runtimeException) {
            log.error("Runtime exception occurred: {}", runtimeException.getMessage());
            throw new PostException("Failed to create post: " + runtimeException.getMessage());
        }
    }

    @Override
    public List<PostResponseDTO> getPostByUser(int userId) {
        Users users = userRepository.findById(userId).orElseThrow(() -> {
            log.error("User with id {} not found", userId);
            return new UserException("User with id " + userId + " not found");
        });
        try {
            return postRepository.findByUsers(users)
                    .stream()
                    .map(PostMapper::toPostResponseDTO)
                    .toList();
        } catch (DataAccessException exception) {
            log.error("Error occurred while fetching post: {}", exception.getMessage());
            throw new PostException("Failed to fetch post due to database error.");
        }
    }

    @Override
    public List<PostResponseDTO> getPostByCategory(int categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> {
            log.error("Category with id {} not found", categoryId);
            return new CategoryException("Category with id " + categoryId + " not found");
        });
        try {
            return postRepository.findByCategory(category)
                    .stream()
                    .map(PostMapper::toPostResponseDTO)
                    .toList();
        } catch (DataAccessException exception) {
            throw new PostException("Failed to fetch post due to database error.");
        }
    }

    @Override
    public PostResponseDTO getPostById(int postId) {
        return postRepository.findById(postId)
                .map(post -> PostMapper.toPostResponseDTO(post))
                .orElseThrow(()-> {
                    log.error("Post with id {} not found", postId);
                    return new PostException("Post with id " + postId + " not found");
                });
    }

    @Override
    public PostResponseModel getAllPosts(int pageNo, int pageSize, String sortBy, String sortDir) {
        try {
            Sort sort;
            if ("ASC".equals(sortDir)) {
                sort = Sort.by(sortBy).ascending();
            } else {
                sort = Sort.by(sortBy).descending();
            }
            Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
            Page<Post> pagePost = postRepository.findAll(pageable);
            List<PostResponseDTO> postResponseDTOList = pagePost.stream()
                    .map(PostMapper::toPostResponseDTO)
                    .toList();
            return PostMapper.toPostResponseModel(pagePost, postResponseDTOList);
        } catch (DataAccessException exception) {
            throw new PostException("Failed to fetch posts due to database error.");
        }

    }

    @Override
    public void deletePostById(int postId) {
        try {
            postRepository.deleteById(postId);
        } catch (DataAccessException dataAccessException) {
            log.error("Error occurred while deleting post: {}", dataAccessException.getMessage());
            throw new PostException(dataAccessException.getMessage());
        }
    }
}
