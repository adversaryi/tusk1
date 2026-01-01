package danila.www.tusk.controler;

import danila.www.tusk.DTO.User.UserRequestDTO;
import danila.www.tusk.DTO.User.UserResponseDTO;
import danila.www.tusk.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
public class UserControler {
    private final UserService userService;


    @PostMapping
    public UserResponseDTO createUser(@RequestBody @Valid UserRequestDTO user) {
        return userService.createUser(user);
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@RequestBody @Valid UserRequestDTO user,@PathVariable Long id) {
        return userService.updateUser(id, user);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable Long id) {
        userService.deleteUserById(id);
    }
}
