package com.firdose.linkedinProject.postService.service.impl;

import com.firdose.linkedinProject.postService.dto.PostCreateRequestDto;
import com.firdose.linkedinProject.postService.dto.PostDto;
import com.firdose.linkedinProject.postService.entity.Post;
import com.firdose.linkedinProject.postService.exception.ResourceNotFoundException;
import com.firdose.linkedinProject.postService.repository.PostRepository;
import com.firdose.linkedinProject.postService.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public PostDto createPost(PostCreateRequestDto postCreateRequestDto, Long userId) {
        log.info("Creating post for userId: {}", userId);
        Post post = modelMapper.map(postCreateRequestDto, Post.class);
        post.setUserId(userId);
        Post savedPost = postRepository.save(post);
        log.info("Post created with id: {}", savedPost.getId());
        return modelMapper.map(savedPost, PostDto.class);
    }

    @Override
    public PostDto getPostById(Long postId) {
        log.info("Fetching post with id: {}", postId);
        Post post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + postId));
        return modelMapper.map(post, PostDto.class);
    }

    @Override
    public List<PostDto> getAllPosts(Long userId) {
        log.info("Fetching all posts");
        List<Post> postList = postRepository.findByUserId(userId);
        return postList.stream().map(post -> modelMapper.map(post, PostDto.class)).collect(Collectors.toList());
    }
}
