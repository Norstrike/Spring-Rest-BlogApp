package com.spring.BlogApp.model;

import com.spring.BlogApp.dto.PostResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostResponseModel {

    private int pageNo;

    private int pageSize;

    private long totalElements;

    private int totalPages;

    private boolean lastPage;

    private List<PostResponseDTO> post;
}
