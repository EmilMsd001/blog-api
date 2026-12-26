package az.itbrains.blog.controllers;

import az.itbrains.blog.dtos.tag.TagCreateDTO;
import az.itbrains.blog.dtos.tag.TagDTO;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping
    public ResponseEntity<ApiPayload<List<TagDTO>>> getAll(@RequestParam(defaultValue = "1") int page,
                                                           @RequestParam(defaultValue = "10") int limit) {
        return new ResponseEntity<>(tagService.getTags(page, limit), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiPayload<TagDTO>> create(@Validated @RequestBody TagCreateDTO createDTO) {
        return new ResponseEntity<>(tagService.createTag(createDTO), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        return new ResponseEntity<>(tagService.deleteTag(id), HttpStatus.OK);
    }
}