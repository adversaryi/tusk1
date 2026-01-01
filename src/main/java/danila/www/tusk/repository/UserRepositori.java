package danila.www.tusk.repository;

import danila.www.tusk.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepositori extends JpaRepository<User, Long> {
     List<User>findUserByFullName(String fullName);


}
