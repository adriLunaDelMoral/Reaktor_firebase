package es.iesjandula.reaktor.firebase.models;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user_role")
public class UserRole
{
    @EmbeddedId
    private UserRoleId userRoleId;

    @ManyToOne
    @JoinColumn(name = "id_user")
    @MapsId("idUser")
    private User idUser;

    @ManyToOne
    @JoinColumn(name = "id_role")
    @MapsId("idRole")
    private Role idRole;
}
