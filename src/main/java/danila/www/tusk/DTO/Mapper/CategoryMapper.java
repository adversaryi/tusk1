package danila.www.tusk.DTO.Mapper;


import danila.www.tusk.DTO.Category.CategoryRequestDTO;
import danila.www.tusk.DTO.Category.CategoryResponseDTO;
import danila.www.tusk.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO Dto) {
        Category category = new Category();
        category.setName(Dto.getName());
        return category;
    }

    public Category updateEntity(CategoryRequestDTO Dto, Category entity) {
        entity.setName(Dto.getName());
        return entity;
    }

    public CategoryResponseDTO toDto(Category category) {
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setName(category.getName());
        dto.setId(category.getId());
        return dto;
    }

}
