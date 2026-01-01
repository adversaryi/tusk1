package danila.www.tusk.repository;

import danila.www.tusk.model.Tusk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TuskReository extends JpaRepository<Tusk, Long> {

    List<Tusk> findByCategory_Id(Long categoryid);

    List<Tusk> findByCategory_Name(String name);


    List<Tusk> findAllByUser_Id(Long userid);
}
