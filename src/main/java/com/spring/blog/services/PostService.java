package com.spring.blog.services;

import com.spring.blog.domain.dtos.CreatePostRequest;
import com.spring.blog.domain.dtos.UpdatePostRequest;
import com.spring.blog.domain.entities.Post;
import com.spring.blog.domain.entities.User;

import java.util.List;
import java.util.UUID;

public interface PostService {
    Post getPost(UUID postId);
    List<Post> getAllPosts(UUID categoryId, UUID tagId);
    List<Post> getDraftPosts(User user);
    Post createPost(User user, CreatePostRequest createPostRequest);
    Post updatePost(UUID userId, UpdatePostRequest updatePostRequest);
    void deletePost(UUID postId);
}
