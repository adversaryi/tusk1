package danila.www.tusk.service;

import danila.www.tusk.DTO.Mapper.TuskMapper;
import danila.www.tusk.DTO.Tusk.TuskRequestDTO;
import danila.www.tusk.DTO.Tusk.TuskResponseDto;
import danila.www.tusk.model.Category;
import danila.www.tusk.model.Tusk;
import danila.www.tusk.model.User;
import danila.www.tusk.repository.CategoryRespository;
import danila.www.tusk.repository.TuskReository;
import danila.www.tusk.repository.UserRepositori;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class TuskService {
    private final TuskReository tuskReository;
    private final TuskMapper tuskMapper;
    private final CategoryRespository categoryRespository;
    private final UserRepositori userRepositori;

    public List<TuskResponseDto> getAll() {
        return tuskReository.findAll().stream().
                map(tuskMapper::toDto).
                collect(Collectors.
                        toList());
    }
    public TuskResponseDto getById(Long id) {
        Tusk tusk = tuskReository.findById(id).orElseThrow(()-> new RuntimeException("not found id"+id));
        return tuskMapper.toDto(tusk);
    }

    public List<TuskResponseDto> getAllUserTusk(Long userId) {
        if (!userRepositori.existsById(userId)){
            throw new RuntimeException("user not found");
        }
        return tuskReository.findAllByUser_Id(userId).stream().map(tuskMapper::toDto).toList();

    }

    public TuskResponseDto creat (TuskRequestDTO dto, Category category, User user){
        User user1 =userRepositori.findById(dto.getUserId()).orElseThrow(()-> new RuntimeException("user not found"));
        Category category1 = categoryRespository.findById(dto.getCategoryId()).orElseThrow(()-> new RuntimeException("category not found"));
        Tusk tusk = tuskMapper.toEntity(dto,category,user);
        tusk.setCategory(category1);
        tusk.setUser(user1);
        tuskReository.save(tusk);
        return tuskMapper.toDto(tusk);
    }

    public TuskResponseDto update(TuskRequestDTO dto, Long id) {
        Tusk tusk = tuskReository.findById(id).orElseThrow(()-> new RuntimeException("not found id"+id));
        tuskMapper.updateEntity(dto, tusk);
        return tuskMapper.toDto(tusk);
    }

    public TuskResponseDto  updateSatus(TuskRequestDTO dto, Long id) {
        Tusk tusk = tuskReository.findById(id).orElseThrow(()-> new RuntimeException("not found id"+id));
        tuskMapper.updateStatusEntity(dto, tusk);
        return tuskMapper.toDto(tusk);
    }
    public void delete(Long id) {
        tuskReository.deleteById(id);
    }

}
