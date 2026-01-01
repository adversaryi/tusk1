package danila.www.tusk.service;

import danila.www.tusk.DTO.Mapper.UserMapper;
import danila.www.tusk.DTO.User.UserRequestDTO;
import danila.www.tusk.DTO.User.UserResponseDTO;
import danila.www.tusk.model.User;
import danila.www.tusk.repository.UserRepositori;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {
   private final UserRepositori userRepositori;
   private final UserMapper userMapper;

   public List<UserResponseDTO> getAllUsers() {
    return userRepositori.findAll().stream().
            map(userMapper::toDTO).
            collect(Collectors.toList());
   }

   public UserResponseDTO getUserById(Long id) {
       User user = userRepositori.findById(id).orElseThrow(()->new RuntimeException("User Not Found id"+id));
       return userMapper.toDTO(user);
   }

   public void deleteUserById(Long id) {
       userRepositori.deleteById(id);
   }

   public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
       User user = userMapper.toEntity(userRequestDTO);
       User savedUser = userRepositori.save(user);
       return userMapper.toDTO(savedUser);
   }
   public UserResponseDTO updateUser(Long id, UserRequestDTO DTO) {
       User user = userRepositori.findById(id).orElseThrow(()-> new RuntimeException("User Not Found id"+id));
       userMapper.update(DTO,user);
       User updatedUser = userRepositori.save(user);
       return userMapper.toDTO(updatedUser);
   }


}
