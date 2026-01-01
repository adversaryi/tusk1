package danila.www.tusk.DTO.Tusk;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TuskRequestDTO {

    @NotNull
    @Size(min = 2, max = 15,message = "")
    private String title;

    @NotBlank
    @Size(min = 10,max = 100)
    private String description;

    @NotNull
    private String status;

    @NotNull
    private Long categoryId;

    @NotNull
    private Long userId;


}
