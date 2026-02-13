package es.iesjandula.reaktor.firebase.auth;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.iesjandula.reaktor.firebase.models.Role;
import es.iesjandula.reaktor.firebase.models.User;
import es.iesjandula.reaktor.firebase.models.UserRole;
import es.iesjandula.reaktor.firebase.models.UserRoleId;
import es.iesjandula.reaktor.firebase.repository.IRoleRepository;
import es.iesjandula.reaktor.firebase.repository.IUserRepository;
import es.iesjandula.reaktor.firebase.repository.IUserRoleRepository;
import es.iesjandula.reaktor.firebase.utils.Constants;

@Service
public class UserRolesService
{
    private final IUserRepository userRepo;
    private final IRoleRepository roleRepo;
    private final IUserRoleRepository userRoleRepo;

    public UserRolesService(IUserRepository userRepo, IRoleRepository roleRepo, IUserRoleRepository userRoleRepo)
    {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.userRoleRepo = userRoleRepo;
    }

    @Transactional
    public User ensureUser(String firebaseUid, String email)
    {
        User user = this.userRepo.findByEmail(email);
        if (user != null) return user;

        user = new User();
        user.setFirebaseUid(firebaseUid);
        user.setEmail(email);
        user.setActive(true);
        user = this.userRepo.save(user);

        Role roleUser = this.roleRepo.findByRole(Constants.ROLE_USER);
        if (roleUser != null)
        {
            UserRoleId id = new UserRoleId(user.getId(), roleUser.getId());
            UserRole ur = new UserRole();
            ur.setUserRoleId(id);
            ur.setIdUser(user);
            ur.setIdRole(roleUser);
            this.userRoleRepo.saveAndFlush(ur);
        }

        return user;
    }

    public List<String> loadRoles(User user)
    {
        List<UserRole> urs = this.userRoleRepo.findByIdUser(user);
        List<String> roles = new ArrayList<>();
        for (UserRole ur : urs)
        {
            roles.add(ur.getIdRole().getRole());
        }
        return roles;
    }
}
