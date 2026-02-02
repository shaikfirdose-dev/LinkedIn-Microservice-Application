package com.firdose.linkedinProject.postService.service.impl;

import com.firdose.linkedinProject.postService.entity.Post;
import com.firdose.linkedinProject.postService.entity.PostLike;
import com.firdose.linkedinProject.postService.exception.BadRequestException;
import com.firdose.linkedinProject.postService.exception.ResourceNotFoundException;
import com.firdose.linkedinProject.postService.repository.PostLikeRepository;
import com.firdose.linkedinProject.postService.repository.PostRepository;
import com.firdose.linkedinProject.postService.service.PostLikeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostLikeServiceImpl implements PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;

    @Transactional
    @Override
    public void likePost(Long postId) {
        Long userId = 1L; // This should be fetched from the authenticated user context
        log.info("User with id {} is liking post with id {}", userId, postId);
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + postId));
        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);
        if (alreadyLiked) {
            log.warn("User with id {} has already liked post with id {}", userId, postId);
            throw new BadRequestException("You cannot like the post again");
        }

        PostLike postLike = new PostLike();
        postLike.setPostId(postId);
        postLike.setUserId(userId);
        postLikeRepository.save(postLike);
        log.info("User with id {} liked post with id {}", userId, postId);

        //TODO: Send notification to post user
    }

    @Transactional
    @Override
    public void unlikePost(Long postId) {
        Long userId = 1L; // This should be fetched from the authenticated user context
        log.info("User with id {} is unliking post with id {}", userId, postId);
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + postId));
        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);

        if (!alreadyLiked) {
            log.warn("User with id {} has not liked post with id {}", userId, postId);
            throw new BadRequestException("You cannot unlike a post you haven't liked");
        }

        postLikeRepository.deleteByUserIdAndPostId(userId, postId);
        log.info("User with id {} unliked post with id {}", userId, postId);
    }
}
