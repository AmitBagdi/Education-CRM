package in.LearniflyEducation.main.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import in.LearniflyEducation.main.entity.UserAccount;

/**
 * Adapts our application's UserAccount entity to Spring Security's
 * UserDetails contract.
 */
public class UserAccountPrincipal implements UserDetails {

    private final UserAccount account;

    public UserAccountPrincipal(UserAccount account) {
        this.account = account;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
                new SimpleGrantedAuthority("ROLE_" + account.getRole().name())
        );
    }

    @Override
    public String getPassword() {
        return account.getPasswordHash();
    }

    /**
     * Spring Security calls this the username, but in our application
     * the email address is the unique login identifier.
     */
    @Override
    public String getUsername() {
        return account.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return account.isEnabled();
    }

    public Long getAccountId() {
        return account.getId();
    }

    public UserAccount getAccount() {
        return account;
    }
}

