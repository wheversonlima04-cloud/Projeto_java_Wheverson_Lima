package com.turmab.helpdesk.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import com.turmab.helpdesk.services.DBService;

/**
 * Classe de configuração específica para o perfil de desenvolvimento ("dev").
 * <p>
 * Esta configuração é ativada apenas quando o perfil 'dev' está ativo no Spring,
 * o que geralmente é definido na propriedade {@code spring.profiles.active}.
 * É responsável por configurar beans e inicializar dados para o ambiente de desenvolvimento.
 */
@Configuration
@Profile("dev")
public class DevConfig {

    @Autowired
    private DBService dbService;

    /**
	 * Injeta o valor da propriedade 'spring.jpa.hibernate.ddl-auto' do arquivo
	 * de configuração. Este valor determina a estratégia de geração do esquema
	 * do banco de dados (ex: 'create', 'update', 'none').
	 */
    @Value("${spring.jpa.hibernate.ddl-auto}")
    private String strategy;

    /**
	 * Cria um bean que executa o método de instanciação do banco de dados.
	 * <p>
	 * A lógica condicional verifica se o banco de dados já foi avaliado ou se a
	 * estratégia de geração não é 'create'. Isso previne a duplicação de dados
	 * a cada reinicialização da aplicação quando a estratégia é 'update' ou 'none'.
	 *
	 * @return {@code false} para indicar que o bean foi processado, sem a necessidade
	 * de um valor de retorno específico.
	 */
    @Bean
    public boolean instanciaDB() {
        if ("create".equals(strategy)) {
            this.dbService.instanciaDB();
        }
        return false;
    }
}