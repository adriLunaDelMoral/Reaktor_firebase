package es.iesjandula.reaktor.firebase.models;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class UserRoleId implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long idUser;
    private Long idRole;
}
