package com.turmab.helpdesk.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.turmab.helpdesk.domain.Pessoa;

/**
 * Essa interface lida com as buscas na tabela de Pessoa.
 * Ela já vem com os métodos básicos (salvar, buscar por id, deletar) por causa
 * do JpaRepository. A gente só adicionou aqui os métodos extras que precisávamos:
 * um pra buscar por CPF e outro por E-mail.
 */
public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {

	/**
	 * Busca uma pessoa pelo CPF no banco de dados.
	 * O legal é que só de dar esse nome pro método ('findByCpf'), o Spring Data JPA
	 * já sabe qual query SQL ele precisa montar. Retorna um Optional pra gente
	 * não ter que se preocupar com 'null' se não encontrar ninguém.
	 */
    Optional<Pessoa> findByCpf(String cpf);

    /**
	 * Funciona igual ao findByCpf, mas busca pelo e-mail da pessoa.
	 */
    Optional<Pessoa> findByEmail(String email);
}