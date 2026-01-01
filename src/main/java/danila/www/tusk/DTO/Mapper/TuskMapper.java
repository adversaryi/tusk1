package danila.www.tusk.DTO.Mapper;

import danila.www.tusk.DTO.Tusk.TuskRequestDTO;
import danila.www.tusk.DTO.Tusk.TuskResponseDto;
import danila.www.tusk.model.Category;
import danila.www.tusk.model.Tusk;
import danila.www.tusk.model.User;
import org.springframework.stereotype.Component;

@Component
public class TuskMapper {
    public Tusk toEntity(TuskRequestDTO dto, Category category, User user) {
        Tusk tusk = new Tusk();
        tusk.setTitle(dto.getTitle());
        tusk.setDescription(dto.getDescription());
        tusk.setStatus(Tusk.Status.valueOf(dto.getStatus()));
        tusk.setCategory(category);
        tusk.setUser(user);
        return tusk;
    }

    public Tusk updateEntity(TuskRequestDTO dto, Tusk tusk) {
        tusk.setTitle(dto.getTitle());
        tusk.setDescription(dto.getDescription());
        tusk.setStatus(Tusk.Status.valueOf(dto.getStatus()));
        return tusk;
    }
    public Tusk updateStatusEntity(TuskRequestDTO dto, Tusk tusk) {
        tusk.setStatus(Tusk.Status.valueOf(dto.getStatus()));
        return tusk;
    }

    public TuskResponseDto toDto(Tusk tusk) {
        TuskResponseDto dto = new TuskResponseDto();
        dto.setTitle(tusk.getTitle());
        dto.setDescription(tusk.getDescription());
        dto.setStatus(tusk.getStatus().toString());
        dto.setCategoryId(tusk.getCategory().getId());
        dto.setId(tusk.getId());
        dto.setUserId(tusk.getUser().getId());
        return dto;
    }
}
