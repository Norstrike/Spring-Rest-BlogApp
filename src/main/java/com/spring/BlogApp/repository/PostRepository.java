package com.spring.BlogApp.repository;

import com.spring.BlogApp.model.Category;
import com.spring.BlogApp.model.Post;
import com.spring.BlogApp.model.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {

    List<Post> findByUsers(Users users);

    List<Post> findByCategory(Category category);

    @EntityGraph(attributePaths = {"commentList", "category", "users"})
    Page<Post> findAll(Pageable pageable);



}
