package com.turmab.helpdesk.services;

import java.util.List;
import java.util.Optional;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.turmab.helpdesk.domain.Pessoa;
import com.turmab.helpdesk.domain.Cliente;
import com.turmab.helpdesk.domain.dtos.ClienteDTO;
import com.turmab.helpdesk.repositories.PessoaRepository;
import com.turmab.helpdesk.repositories.ClienteRepository;
import com.turmab.helpdesk.resources.exceptions.DataIntegrityViolationException;
import com.turmab.helpdesk.resources.exceptions.ObjectNotFoundException;

/**
 * Essa classe concentra todas as regras de negócio e lógicas relacionadas ao Cliente.
 * É aqui que a gente valida se um CPF já existe, criptografa a senha antes de salvar
 * e garante que um cliente com chamados não seja deletado, por exemplo.
 */
@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;
    @Autowired
    private PessoaRepository pessoaRepository;
    @Autowired
    private BCryptPasswordEncoder encoder;

    /**
     * Busca um cliente pelo ID. Se não achar, lança a exceção 'ObjectNotFoundException'.
     */
    public Cliente findById(Integer id) {
        Optional<Cliente> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! Id: " + id));
    }

    /**
     * Busca todos os clientes do banco de dados.
     */
    public List<Cliente> findAll() {
        return repository.findAll();
    }

    /**
     * Cria um novo cliente. Ele primeiro zera o ID pra garantir que é um registro novo,
     * criptografa a senha, chama o método de validação de CPF e E-mail, e só então
     * salva o novo cliente no banco.
     */
    public Cliente create(ClienteDTO objDTO) {
        objDTO.setId(null);
        objDTO.setSenha(encoder.encode(objDTO.getSenha()));
        validaPorCpfEEmail(objDTO);
        Cliente newObj = new Cliente(objDTO);
        return repository.save(newObj);
    }

    /**
     * Atualiza os dados de um cliente. Ele busca o cliente antigo, checa se a senha
     * foi alterada pra poder criptografar a nova, valida o CPF e E-mail pra ver se
     * não vai conflitar com outro usuário, e por fim salva as alterações.
     */
    public Cliente update(Integer id, @Valid ClienteDTO objDTO) {
        objDTO.setId(id);
        Cliente oldObj = findById(id);
        
        if (!objDTO.getSenha().equals(oldObj.getSenha())) {
            objDTO.setSenha(encoder.encode(objDTO.getSenha()));
        }
        
        validaPorCpfEEmail(objDTO);
        oldObj = new Cliente(objDTO);
        return repository.save(oldObj);
    }

    /**
     * Deleta um cliente do banco. Antes de deletar, ele faz uma verificação
     * importante: se o cliente tiver algum chamado associado, a exclusão é barrada
     * pra não quebrar a integridade dos dados.
     */
    public void delete(Integer id) {
        Cliente obj = findById(id);
        if (obj.getChamados().size() > 0) {
            throw new DataIntegrityViolationException("Cliente possui ordens de serviço e não pode ser deletado!");
        }
        repository.deleteById(id);
    }

    /**
     * Método privado que centraliza a validação de CPF e E-mail.
     * Ele verifica se o CPF ou o E-mail que estão chegando no DTO já existem no banco.
     * A checagem 'obj.get().getId() != objDTO.getId()' é o pulo do gato pra permitir
     * que a gente atualize um usuário sem que o próprio CPF/Email dele cause um erro de duplicidade.
     */
    private void validaPorCpfEEmail(ClienteDTO objDTO) {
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