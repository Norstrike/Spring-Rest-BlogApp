package com.spring.BlogApp.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {

    private int userId;

    private String userName;

    private String email;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String password;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
