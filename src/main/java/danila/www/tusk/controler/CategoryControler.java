package danila.www.tusk.controler;

import danila.www.tusk.DTO.Category.CategoryRequestDTO;
import danila.www.tusk.DTO.Category.CategoryResponseDTO;
import danila.www.tusk.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/category")
@RequiredArgsConstructor
public class CategoryControler {
    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public CategoryResponseDTO getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    @PostMapping
    public CategoryResponseDTO createCategory(@RequestBody @Valid  CategoryRequestDTO categoryRequestDTO) {
        return categoryService.createCategory(categoryRequestDTO);

    }

    @PutMapping("/{id}")
    public CategoryResponseDTO updateCategory(@RequestBody @Valid CategoryRequestDTO categoryRequestDTO,@PathVariable Long id) {
        return categoryService.updateCategory(categoryRequestDTO,id);
    }
}
