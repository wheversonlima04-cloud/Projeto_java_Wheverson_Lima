package com.turmab.helpdesk.services;

import java.util.List;
import java.util.Optional;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.turmab.helpdesk.domain.Pessoa;
import com.turmab.helpdesk.domain.Tecnico;
import com.turmab.helpdesk.domain.dtos.TecnicoDTO;
import com.turmab.helpdesk.repositories.PessoaRepository;
import com.turmab.helpdesk.repositories.TecnicoRepository;
import com.turmab.helpdesk.resources.exceptions.DataIntegrityViolationException;
import com.turmab.helpdesk.resources.exceptions.ObjectNotFoundException;

/**
 * Essa classe é o "cérebro" para as operações relacionadas aos Técnicos.
 * <p>
 * Aqui ficam as regras de negócio, como validar CPF/Email, criptografar senhas
 * e garantir que um técnico com chamados não seja excluído. É a camada que
 * faz a ponte entre o Controller e o Banco de Dados.
 */
@Service
public class TecnicoService {

    @Autowired
    private TecnicoRepository repository;
    @Autowired
    private PessoaRepository pessoaRepository;
    @Autowired
    private BCryptPasswordEncoder encoder;

    /**
     * Busca todos os técnicos cadastrados no sistema.
     */
    public Tecnico findById(Integer id) {
        Optional<Tecnico> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }

    /**
     * Busca todos os técnicos cadastrados no sistema.
     */
    public List<Tecnico> findAll() {
        return repository.findAll();
    }

    /**
     * Cria um novo técnico. Garante que o ID seja nulo, criptografa a senha,
     * valida se o CPF e o E-mail já não estão em uso, e então salva no banco.
     */
    public Tecnico create(TecnicoDTO objDTO) {
        objDTO.setId(null);
        objDTO.setSenha(encoder.encode(objDTO.getSenha())); // Criptografa a senha
        validaPorCpfEEmail(objDTO);
        Tecnico newObj = new Tecnico(objDTO);
        return repository.save(newObj);
    }

    /**
     * Atualiza os dados de um técnico. Ele busca o técnico antigo pra comparar,
     * criptografa a senha (se ela foi alterada), faz a validação de CPF e E-mail
     * novamente e por fim salva as mudanças.
     */
    public Tecnico update(Integer id, @Valid TecnicoDTO objDTO) {
        objDTO.setId(id);
        Tecnico oldObj = findById(id);
        
        // Se a senha não for a mesma (criptografada), atualiza
        if (!objDTO.getSenha().equals(oldObj.getSenha())) {
            objDTO.setSenha(encoder.encode(objDTO.getSenha()));
        }

        validaPorCpfEEmail(objDTO);
        oldObj = new Tecnico(objDTO);
        return repository.save(oldObj);
    }

    /**
     * Deleta um técnico. A regra de negócio mais importante aqui é a verificação
     * se o técnico possui chamados associados. Se tiver, a exclusão é bloqueada
     * para manter a integridade do sistema.
     */
    public void delete(Integer id) {
        Tecnico obj = findById(id);
        if (obj.getChamados().size() > 0) {
            throw new DataIntegrityViolationException("Técnico possui ordens de serviço e não pode ser deletado!");
        }
        repository.deleteById(id);
    }

    /**
     * Método que faz a validação de CPF e E-mail, evitando duplicidade.
     * A checagem 'obj.get().getId() != objDTO.getId()' é essencial para que a
     * atualização de um técnico não falhe por causa do CPF ou E-mail dele mesmo.
     */
    private void validaPorCpfEEmail(TecnicoDTO objDTO) {
        Optional<Pessoa> obj = pessoaRepository.findByCpf(objDTO.getCpf());
        if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("CPF já cadastrado no sistema!");
        }

        obj = pessoaRepository.findByEmail(objDTO.getEmail());
        if (obj.isPresent() && obj.get().getId() != objDTO.getId()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado no sistema!");
        }
    }
}