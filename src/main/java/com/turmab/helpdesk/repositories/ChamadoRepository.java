package com.turmab.helpdesk.repositories;

import com.turmab.helpdesk.domain.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Essa é a interface que "conversa" com a tabela de Chamados no banco de dados.
 * A gente só precisa estender JpaRepository, passando a entidade (Chamado) e o tipo
 * do ID dela (Integer), e o Spring já cria pra gente todos os métodos básicos de
 * acesso ao banco (salvar, buscar, deletar, etc.) sem precisar escrever mais nada.
 */
public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {
}