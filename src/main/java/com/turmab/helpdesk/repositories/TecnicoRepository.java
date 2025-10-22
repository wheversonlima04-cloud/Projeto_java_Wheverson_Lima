package com.turmab.helpdesk.repositories;

import com.turmab.helpdesk.domain.Tecnico;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Essa interface é o nosso ponto de acesso para a tabela de Tecnicos no banco de dados.
 * Só por estender JpaRepository, o Spring já nos dá de graça todos os métodos
 * que precisamos para manipular os dados de um técnico (salvar, buscar, etc.),
 * sem a gente precisar escrever o código.
 */
public interface TecnicoRepository extends JpaRepository<Tecnico, Integer> {
}