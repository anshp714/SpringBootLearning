package com.java.prod_ready_feature.prod_ready_feature.services;

import com.java.prod_ready_feature.prod_ready_feature.dto.PostDTO;

import java.util.List;

public interface PostService {
    List<PostDTO> getAllPosts();
    PostDTO createNewPost(PostDTO inputPost);


    PostDTO getPostById(Long postId);


    PostDTO updatePost(PostDTO inputPost, Long postId);
}

