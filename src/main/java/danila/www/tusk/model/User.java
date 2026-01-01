package danila.www.tusk.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",nullable = false)
    private String fullName;

    @OneToMany(mappedBy = "user")
    private List<Tusk> tusks = new ArrayList<>();



}
