package com.spring.blog.domain.dtos;

import com.spring.blog.domain.PostStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreatePostRequest {

    private String title;
    private String content;
    private PostStatus status;
    private UUID categoryId;
    private Set<UUID> tagIds;
}
