package danila.www.tusk.DTO.Category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequestDTO {
    @NotBlank
    @Size(min = 2, max = 50)
    private String name;
}
