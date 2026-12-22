package tech.smurl.formrelay.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import tech.smurl.formrelay.config.UserPrincipal;
import tech.smurl.formrelay.entity.UserEntity;
import tech.smurl.formrelay.repository.UsersRepository;

@Service
public class FormUserDetailService implements UserDetailsService {

    private final UsersRepository usersRepository;

    public FormUserDetailService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity entity = usersRepository.findByEmail(username);
        return new UserPrincipal(entity);
    }
}
