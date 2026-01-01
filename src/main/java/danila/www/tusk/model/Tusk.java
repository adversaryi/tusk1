package danila.www.tusk.model;

import jakarta.persistence.*;
import lombok.Data;

@Table(name = "tusk")
@Entity
@Data
public class Tusk {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title",nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    public enum Status {
        AT_WORK,
        COMPLETED,
        CANSEL,
    }

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;




}
