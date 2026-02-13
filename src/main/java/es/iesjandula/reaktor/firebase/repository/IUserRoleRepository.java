package es.iesjandula.reaktor.firebase.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.iesjandula.reaktor.firebase.models.User;
import es.iesjandula.reaktor.firebase.models.UserRole;
import es.iesjandula.reaktor.firebase.models.UserRoleId;

public interface IUserRoleRepository extends JpaRepository<UserRole, UserRoleId>
{
    List<UserRole> findByIdUser(User user);
}
