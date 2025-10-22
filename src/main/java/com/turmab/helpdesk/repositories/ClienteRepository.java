package com.turmab.helpdesk.repositories;

import com.turmab.helpdesk.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Essa interface é a nossa ponte para a tabela de Clientes no banco de dados.
 * Assim como as outras, a gente só estende JpaRepository e o Spring cria
 * automaticamente todos os métodos para salvar, buscar, atualizar e deletar
 * um Cliente, sem precisar escrever nenhuma query SQL.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}