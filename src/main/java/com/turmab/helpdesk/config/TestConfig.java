package com.turmab.helpdesk.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import com.turmab.helpdesk.services.DBService;

/**
 * Classe de configuração específica para o perfil de teste ("test").
 * <p>
 * Esta configuração é ativada quando o perfil 'test' está ativo no Spring,
 * sendo responsável por instanciar um banco de dados em memória (H2)
 * e populá-lo com dados iniciais para a execução de testes.
 */
@Configuration
@Profile("test")
public class TestConfig {

    @Autowired
    private DBService dbService;

    /**
	 * Define um Bean que executa o método de instanciação do banco de dados.
	 * <p>
	 * Este método é invocado automaticamente pelo Spring na inicialização da aplicação
	 * sempre que o perfil de teste ("test") estiver ativo, garantindo que o banco
	 * seja populado para os testes.
	 */
    @Bean
    public void instanciaDB() {
        this.dbService.instanciaDB();
    }
}