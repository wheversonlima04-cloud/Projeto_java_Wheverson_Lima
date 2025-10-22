package com.turmab.helpdesk.resources;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.turmab.helpdesk.domain.Chamado;
import com.turmab.helpdesk.domain.dtos.ChamadoDTO;
import com.turmab.helpdesk.services.ChamadoService;

/**
 * Essa classe é a nossa porta de entrada para tudo relacionado a Chamados.
 * É aqui que a gente define os endpoints da API (as URLs) que o front-end
 * vai chamar pra criar, ler, atualizar e deletar um chamado.
 */
@RestController
@RequestMapping(value = "/chamados")
public class ChamadoResource {

    @Autowired
    private ChamadoService service;

    /**
	 * Endpoint pra buscar um único chamado pelo seu ID.
	 * Exemplo de requisição: GET /chamados/1
	 */
    @GetMapping(value = "/{id}")
    public ResponseEntity<ChamadoDTO> findById(@PathVariable Integer id) {
        Chamado obj = service.findById(id);
        return ResponseEntity.ok().body(new ChamadoDTO(obj));
    }

    /**
	 * Endpoint pra listar todos os chamados que estão no banco de dados.
	 * Exemplo de requisição: GET /chamados
	 */
    @GetMapping
    public ResponseEntity<List<ChamadoDTO>> findAll() {
        List<Chamado> list = service.findAll();
        List<ChamadoDTO> listDTO = list.stream().map(ChamadoDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    /**
	 * Endpoint pra criar um novo chamado. O @Valid ali é pra garantir que
	 * as validações que a gente colocou no DTO (como @NotNull) sejam checadas.
	 * Exemplo de requisição: POST /chamados
	 */
    @PostMapping
    public ResponseEntity<ChamadoDTO> create(@Valid @RequestBody ChamadoDTO objDTO) {
        Chamado obj = service.create(objDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }
    
    /**
	 * Endpoint pra atualizar um chamado que já existe. Ele recebe o ID do chamado
	 * na URL e os novos dados no corpo da requisição.
	 * Exemplo de requisição: PUT /chamados/1
	 */
    @PutMapping(value = "/{id}")
    public ResponseEntity<ChamadoDTO> update(@PathVariable Integer id, @Valid @RequestBody ChamadoDTO objDTO) {
        Chamado newObj = service.update(id, objDTO);
        return ResponseEntity.ok().body(new ChamadoDTO(newObj));
    }
}