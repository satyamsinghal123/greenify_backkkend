package com.backend.backkend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.backend.backkend.entity.PostEntity;
import com.backend.backkend.entity.UserEntity;
import com.backend.backkend.repository.PostRepository;
import com.backend.backkend.repository.UserRepository;

import java.util.List;

@RestController
public class PostController {

    @Autowired
    private PostRepository postRepo;

    @Autowired
    private UserRepository userRepo;

    // Create a new post
    @PostMapping("/createPost")
    public String createPost(@RequestBody PostEntity post) {
        // Check if user exists
    		UserEntity user = userRepo.findById(post.getUserId()).orElse(null);

        if (user == null) {
            return "User not found!";
        }

        // Save post
        PostEntity savedPost = postRepo.save(post);

        // Add post ID to user's list
        user.getPostIds().add(savedPost.getId());
        userRepo.save(user);

        return "Post created successfully for user: " + user.getEmail();
    }

    // Get all posts by user
    @GetMapping("/posts/{userId}")
    public List<PostEntity> getUserPosts(@PathVariable String userId) {
        return postRepo.findByUserId(userId);
    }
}
