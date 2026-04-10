package com.spring.blog.controllers;

import com.spring.blog.domain.dtos.CreateTagsRequests;
import com.spring.blog.domain.dtos.TagDto;
import com.spring.blog.domain.entities.Tag;
import com.spring.blog.mappers.TagMapper;
import com.spring.blog.services.impl.TagServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagServiceImpl tagService;
    private final TagMapper tagMapper;

    @GetMapping
    public ResponseEntity<List<TagDto>> listTags() {
        List<Tag> tags = tagService.getTags();
        List<TagDto> tagRespons = tags.stream().map(tagMapper::toTagResponse).toList();

        return ResponseEntity.ok(tagRespons);
    }

    @PostMapping
    public ResponseEntity<List<TagDto>> createTags(@RequestBody CreateTagsRequests createTagsRequests) {
        List<Tag> savedTags = tagService.createTags(createTagsRequests.getNames());
        List<TagDto> tagRespons = savedTags.stream()
                .map(tagMapper::toTagResponse).toList();

        return new ResponseEntity<>(
                tagRespons,
                HttpStatus.CREATED
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable UUID id) {
        tagService.deleteTag(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
