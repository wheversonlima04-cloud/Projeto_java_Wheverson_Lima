package com.turmab.helpdesk.security;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.turmab.helpdesk.domain.enums.Perfil;

/**
 * Essa classe é a nossa "tradução" de um usuário do sistema (Pessoa) para um
 * usuário que o Spring Security consegue entender (UserDetails).
 * <p>
 * O Spring Security não sabe o que é um Tecnico ou Cliente, mas ele sabe o que é
 * um UserDetails. Então, a gente pega os dados do nosso usuário (email, senha e perfis)
 * e coloca nesse "formato" que o Spring precisa para fazer a autenticação e
 * autorização.
 */
public class UserSS implements UserDetails {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String email;
    private String senha;
    private Collection<? extends GrantedAuthority> authorities;

    public UserSS(Integer id, String email, String senha, Set<Perfil> perfis) {
        super();
        this.id = id;
        this.email = email;
        this.senha = senha;
        // Converte os perfis do sistema em autoridades compreendidas pelo Spring Security
        this.authorities = perfis.stream()
                .map(p -> new SimpleGrantedAuthority(p.getDescricao()))
                .collect(Collectors.toSet());
    }

    public Integer getId() {
        return id;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return senha;
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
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
        return true;
    }
}