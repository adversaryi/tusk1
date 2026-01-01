package danila.www.tusk.controler;

import danila.www.tusk.DTO.Tusk.TuskRequestDTO;
import danila.www.tusk.DTO.Tusk.TuskResponseDto;
import danila.www.tusk.model.Category;
import danila.www.tusk.model.User;
import danila.www.tusk.service.TuskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tusk")
@RequiredArgsConstructor
public class TuskController {
    private final TuskService tuskService;

    @PostMapping
    public TuskResponseDto creat (@RequestBody @Valid TuskRequestDTO DTO, Category category, User user) {
        return tuskService.creat(DTO, category,user);
    }
    @PutMapping("/{id}")
    public TuskResponseDto update(@PathVariable Long id, @RequestBody @Valid TuskRequestDTO DTO) {
        return tuskService.update(DTO, id);
    }
    @PutMapping("/{id}/status/{status}")
    public TuskResponseDto updateStatus(@PathVariable Long id, @RequestBody @Valid TuskRequestDTO DTO) {
        return tuskService.updateSatus(DTO,id);
    }

    @GetMapping
    public List<TuskResponseDto> all() {
        return tuskService.getAll();
    }
    @GetMapping("/{id}")
    public TuskResponseDto get(@PathVariable Long id) {
        return tuskService.getById(id);
    }
    @GetMapping("/user/{userId}")
    public List<TuskResponseDto> getByUserId(@PathVariable Long userId) {
        return tuskService.getAllUserTusk(userId);
    }
}
