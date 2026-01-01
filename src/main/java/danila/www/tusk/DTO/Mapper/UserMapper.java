package danila.www.tusk.DTO.Mapper;

import danila.www.tusk.DTO.User.UserRequestDTO;
import danila.www.tusk.DTO.User.UserResponseDTO;
import danila.www.tusk.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User  toEntity(UserRequestDTO dto){
        User user = new User();
        user.setFullName(dto.getFullName());
        return user;
    }

    public void update (UserRequestDTO dto,User user){
        user.setFullName(dto.getFullName());
    }


    public UserResponseDTO toDTO(User user){
        UserResponseDTO dto = new UserResponseDTO();
        dto.setFullName(user.getFullName());
        dto.setId(user.getId());
        return dto;
    }
}
