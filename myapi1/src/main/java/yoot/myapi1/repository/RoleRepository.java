package yoot.myapi1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import yoot.myapi1.entity.Role;
import yoot.myapi1.entity.RoleName;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Integer> {
    Optional<Role> findByName(RoleName name);
}
