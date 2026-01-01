package danila.www.tusk.DTO.Tusk;

import lombok.Data;

@Data
public class TuskResponseDto {
    private Long id;
    private Long categoryId;
    private Long userId;
    private String title;
    private String description;
    private String status;
}
