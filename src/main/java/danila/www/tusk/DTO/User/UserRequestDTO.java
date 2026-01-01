package danila.www.tusk.DTO.User;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDTO {
    @NotBlank
    @Size(min = 2,max = 15)
    private String fullName;
}
