package com.firdose.linkedinProject.postService.service;

import com.firdose.linkedinProject.postService.dto.PostCreateRequestDto;
import com.firdose.linkedinProject.postService.dto.PostDto;

import java.util.List;

public interface PostService {

    PostDto createPost(PostCreateRequestDto postCreateRequestDto, Long userId);

    PostDto getPostById(Long postId);

    List<PostDto> getAllPosts(Long userId);
}
