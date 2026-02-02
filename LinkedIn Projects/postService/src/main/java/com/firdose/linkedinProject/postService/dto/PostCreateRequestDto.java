package com.firdose.linkedinProject.postService.dto;

import lombok.Data;

@Data
public class PostCreateRequestDto {

    private String content;  // just content is enough, id and createdAt will be taken care by the system

}
