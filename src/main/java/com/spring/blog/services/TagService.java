package com.spring.blog.services;

import com.spring.blog.domain.dtos.CreateTagsRequests;
import com.spring.blog.domain.entities.Tag;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface TagService {
    List<Tag> getTags();
    List<Tag> createTags(Set<String> names);
    void deleteTag(UUID id);
    Tag getTagById(UUID tagId);
    List<Tag> getTagsByIds(Set<UUID> tagIds);
}
