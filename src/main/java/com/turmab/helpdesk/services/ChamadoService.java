package com.turmab.helpdesk.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.turmab.helpdesk.domain.Chamado;
import com.turmab.helpdesk.domain.Cliente;
import com.turmab.helpdesk.domain.Tecnico;
import com.turmab.helpdesk.domain.dtos.ChamadoDTO;
import com.turmab.helpdesk.domain.enums.Prioridade;
import com.turmab.helpdesk.domain.enums.Status;
import com.turmab.helpdesk.repositories.ChamadoRepository;
import com.turmab.helpdesk.resources.exceptions.ObjectNotFoundException;

/**
 * Essa classe é o "cérebro" de tudo que envolve um Chamado.
 * <p>
 * É aqui que ficam as regras de negócio: como buscar, criar e atualizar um chamado.
 * Ela conversa com o Repository para persistir os dados e usa outros serviços
 * (como TecnicoService e ClienteService) para buscar informações relacionadas.
 */
@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository repository;
    @Autowired
    private TecnicoService tecnicoService;
    @Autowired
    private ClienteService clienteService;

    /**
     * Busca um chamado pelo ID. Se não encontrar, ele lança a nossa exceção
     * personalizada 'ObjectNotFoundException' pra avisar que o chamado não existe.
     */
    public Chamado findById(Integer id) {
        Optional<Chamado> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! ID: " + id));
    }

    /**
     * Busca todos os chamados que estão no banco de dados.
     */
    public List<Chamado> findAll() {
        return repository.findAll();
    }

    /**
     * Cria um novo chamado. Ele primeiro usa o nosso método 'fromDTO' pra transformar
     * os dados da requisição num objeto Chamado de verdade, e depois salva no banco.
     */
    public Chamado create(@Valid ChamadoDTO objDTO) {
        return repository.save(fromDTO(objDTO));
    }
    
    /**
     * Atualiza um chamado que já existe.
     * Primeiro ele chama o findById pra ter certeza que esse chamado realmente existe
     * (se não existir, o findById já lança o erro). Depois, converte o DTO para uma
     * entidade e salva as alterações.
     */
    public Chamado update(Integer id, @Valid ChamadoDTO objDTO) {
        objDTO.setId(id);
        findById(id); // Valida se o chamado existe, senão lança exceção
        Chamado newObj = fromDTO(objDTO);
        return repository.save(newObj);
    }

    /**
     * Método que faz a "mágica" de converter um ChamadoDTO (que vem da requisição)
     * para um Chamado (que vai pro banco).
     * <p>
     * Ele é importante porque, além de copiar os dados básicos, ele vai no banco
     * de dados buscar os objetos completos do Técnico e do Cliente a partir dos IDs.
     * Também é aqui que a gente coloca a regra de negócio de registrar a data de
     * fechamento quando o status do chamado muda para 'ENCERRADO'.
     */
    private Chamado fromDTO(ChamadoDTO objDTO) {
        Tecnico tecnico = tecnicoService.findById(objDTO.getTecnico());
        Cliente cliente = clienteService.findById(objDTO.getCliente());
        
        Chamado chamado = new Chamado();
        if(objDTO.getId() != null) {
            chamado.setId(objDTO.getId());
        }
        
        // Se o status for "ENCERRADO" (código 2), define a data de fechamento
        if(objDTO.getStatus().equals(2)) {
            chamado.setDataFechamento(LocalDate.now());
        }

        chamado.setTecnico(tecnico);
        chamado.setCliente(cliente);
        chamado.setPrioridade(Prioridade.toEnum(objDTO.getPrioridade()));
        chamado.setStatus(Status.toEnum(objDTO.getStatus()));
        chamado.setTitulo(objDTO.getTitulo());
        chamado.setObservacoes(objDTO.getObservacoes());
        return chamado;
    }
}