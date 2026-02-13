package es.iesjandula.reaktor.firebase.config;

import org.springframework.stereotype.Service;

import es.iesjandula.reaktor.firebase.models.Role;
import es.iesjandula.reaktor.firebase.repository.IRoleRepository;
import es.iesjandula.reaktor.firebase.utils.Constants;
import jakarta.annotation.PostConstruct;

@Service
public class InicializacionSistema
{
    private final IRoleRepository roleRepo;

    public InicializacionSistema(IRoleRepository roleRepo)
    {
        this.roleRepo = roleRepo;
    }

    @PostConstruct
    public void createRoles()
    {
        if (this.roleRepo.findByRole(Constants.ROLE_ADMIN) == null)
        {
            this.roleRepo.saveAndFlush(new Role(null, Constants.ROLE_ADMIN));
        }
        if (this.roleRepo.findByRole(Constants.ROLE_USER) == null)
        {
            this.roleRepo.saveAndFlush(new Role(null, Constants.ROLE_USER));
        }
    }
}
