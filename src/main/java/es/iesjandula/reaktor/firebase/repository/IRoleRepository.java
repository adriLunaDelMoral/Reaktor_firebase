package es.iesjandula.reaktor.firebase.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.iesjandula.reaktor.firebase.models.Role;

public interface IRoleRepository extends JpaRepository<Role, Long>
{
    Role findByRole(String role);
}
