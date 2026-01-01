package danila.www.tusk.repository;

import danila.www.tusk.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRespository extends JpaRepository<Category, Long> {

    List<Category> findCategoryByNameContainingIgnoreCase(String name);
    boolean existsCategoryByName(String name);
}
