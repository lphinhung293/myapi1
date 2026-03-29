package yoot.myapi1.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name= "roles")
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true,length = 20)
    private RoleName name;

}
