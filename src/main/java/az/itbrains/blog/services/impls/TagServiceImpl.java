package az.itbrains.blog.services.impls;

import az.itbrains.blog.dtos.tag.TagCreateDTO;
import az.itbrains.blog.dtos.tag.TagDTO;
import az.itbrains.blog.exceptions.ConflictException;
import az.itbrains.blog.exceptions.ResourceNotFoundException;
import az.itbrains.blog.models.Tag;
import az.itbrains.blog.payloads.ApiPayload;
import az.itbrains.blog.payloads.ApiResponse;
import az.itbrains.blog.repositories.TagRepository;
import az.itbrains.blog.services.TagService;
import az.itbrains.blog.utils.PageUtil;
import az.itbrains.blog.utils.SlugUtil;
import az.itbrains.blog.utils.TextUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import az.itbrains.blog.repositories.PostRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;
    private final ModelMapper modelMapper;
    private final PostRepository postRepository;

    @Override
    public ApiPayload<List<TagDTO>> getTags(int page, int limit) {
        Page<Tag> result = tagRepository.findAll(PageUtil.createPageable(page, limit, Sort.by("id")));
        List<TagDTO> tags = result.getContent().stream()
                .map(tag -> modelMapper.map(tag, TagDTO.class)).toList();
        return new ApiPayload<>(true, tags, PageUtil.createMeta(result));
    }

    @Override
    public ApiPayload<TagDTO> createTag(TagCreateDTO createDTO) {
        String name = TextUtil.cleanText(createDTO.getName(), 1, 50);
        String slug = SlugUtil.createSlug(createDTO.getSlug(), name);

        if (tagRepository.findByNameIgnoreCase(name) != null) {
            throw new ConflictException("Bu adda teq artıq mövcuddur.");
        }
        if (tagRepository.findBySlug(slug) != null) {
            throw new ConflictException("Bu slug artıq istifadə olunur.");
        }

        Tag tag = new Tag();
        tag.setName(name);
        tag.setSlug(slug);
        tagRepository.save(tag);
        return new ApiPayload<>(true, modelMapper.map(tag, TagDTO.class));
    }

    @Override
    @Transactional
    public ApiResponse deleteTag(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teq", id));
        postRepository.removeTagFromPosts(id);
        tagRepository.delete(tag);
        return new ApiResponse(true, "Teq silindi.");
    }
}