package com.turmab.helpdesk.services;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.turmab.helpdesk.domain.Pessoa;
import com.turmab.helpdesk.repositories.PessoaRepository;
import com.turmab.helpdesk.security.UserSS;

/**
 * Essa classe é o "detetive" do Spring Security.
 * <p>
 * Quando alguém tenta fazer login, o Spring Security não sabe onde procurar
 * os usuários no nosso banco de dados. Ele pede pra essa classe fazer o serviço:
 * "Ei, UserDetailsService, vai lá no banco e acha pra mim o usuário com este e-mail".
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private PessoaRepository repository;

    /**
	 * É esse o método que o Spring Security chama pra fazer a busca.
	 * <p>
	 * Ele recebe o e-mail que o usuário digitou, usa o nosso PessoaRepository
	 * pra procurar no banco, e se encontrar, cria um novo objeto UserSS
	 * (que é o nosso "tradutor" de usuário) com os dados da pessoa.
	 * Se não encontrar, ele lança a exceção padrão do Spring pra avisar
	 * que o login falhou.
	 */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Pessoa> user = repository.findByEmail(email);
        if (user.isPresent()) {
            return new UserSS(user.get().getId(), user.get().getEmail(), user.get().getSenha(), user.get().getPerfis());
        }
        throw new UsernameNotFoundException("Usuário não encontrado: " + email);
    }
}