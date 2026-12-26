package az.itbrains.blog.services;

import az.itbrains.blog.dtos.tag.TagCreateDTO;
import az.itbrains.blog.dtos.tag.TagDTO;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;

import java.util.List;

public interface TagService {
    ApiPayload<List<TagDTO>> getTags(int page, int limit);
    ApiPayload<TagDTO> createTag(TagCreateDTO createDTO);
    ApiResponse deleteTag(Long id);
}