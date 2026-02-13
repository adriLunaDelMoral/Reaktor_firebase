package es.iesjandula.reaktor.firebase.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.iesjandula.reaktor.firebase.models.User;

public interface IUserRepository extends JpaRepository<User, Long>
{
    User findByEmail(String email);
    User findByFirebaseUid(String firebaseUid);
}
