package pn.bank.bank_ui_service.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.stereotype.Service;
import pn.bank.bank_account_entity.data.ClientEntityImpl;
import pn.bank.bank_ui_service.repo.ClientEntityRepo;

@Service
public class LoginService implements UserDetailsService {

    Logger log = LoggerFactory.getLogger(LoginService.class);


    private ClientEntityImpl client;

    @Autowired
    private ClientEntityRepo clientEntityRepo;


    public ClientEntityImpl getClient() throws Exception {
        String username = null;
        DefaultOidcUser user = (DefaultOidcUser) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        if (user.getAttributes().keySet().contains("preferred_username")) {
            username = user.getAttributes().get("preferred_username").toString().trim();
            UserDetails ud = convertToUserDetails(username);
        }
        System.out.println("RETURNING CLIENT:    " + client);
        return client;
    }

    public UserDetails convertToUserDetails(String login) throws Exception {
       client = clientEntityRepo.findByLogin(login);
        if (client != null) {
        UserDetails ud = User.withUsername(client.getLogin())
                .password(client.getPassword())
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
        return ud;
        } else {
            log.error("No client found");
            throw new Exception("login " + login + " is incorrect");
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        try {
            return this.convertToUserDetails(username);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
