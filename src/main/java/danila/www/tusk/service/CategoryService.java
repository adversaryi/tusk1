package danila.www.tusk.service;

import danila.www.tusk.DTO.Category.CategoryRequestDTO;
import danila.www.tusk.DTO.Category.CategoryResponseDTO;
import danila.www.tusk.DTO.Mapper.CategoryMapper;
import danila.www.tusk.model.Category;
import danila.www.tusk.repository.CategoryRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRespository categoryRespository;
    private final CategoryMapper categoryMapper;

    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO) {
        Category category = categoryMapper.toEntity(categoryRequestDTO);
        Category savedCategory = categoryRespository.save(category);
        return categoryMapper.toDto(savedCategory);
    }

    public CategoryResponseDTO updateCategory(CategoryRequestDTO categoryRequestDTO, Long id) {
        Category category = categoryRespository.findById(id).orElseThrow(()-> new RuntimeException("Category not found"));
        category.setName(categoryRequestDTO.getName());
        Category savedCategory = categoryRespository.save(category);
        return categoryMapper.toDto(savedCategory);
    }

    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRespository.findAll().stream().
                map(categoryMapper::toDto).
                collect(Collectors.toList());
    }

    public CategoryResponseDTO getCategoryById(Long id) {
        Category category = categoryRespository.findById(id).orElseThrow(()-> new RuntimeException("Category not found"));
        return categoryMapper.toDto(category);
    }
}
