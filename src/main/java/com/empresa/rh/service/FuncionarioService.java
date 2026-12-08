package com.empresa.rh.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.empresa.rh.exception.EmailDuplicadoException;
import com.empresa.rh.exception.FuncionarioNaoEncontradoException;
import com.empresa.rh.model.Funcionario;
import com.empresa.rh.repository.FuncionarioRepository;

@Service 
public class FuncionarioService{
    
    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository){
        this.repository = repository;
    }

    public Funcionario cadastrar(Funcionario funcionario){
        if(repository.existByEmail(funcionario.getEmail())){
            throw new EmailDuplicadoException(funcionario.getEmail());
        }

        return repository.save(funcionario);

    }

    public List<Funcionario> listar(){
        return repository.findAll();
    }

    public List<Funcionario> pesquisarPorNome(String nome){
        return repository.findByNomeContaingIgnoreCase(nome);
    }

    public Funcionario funcionarioEditar(Long id, Funcionario dadosAtualizados){
        Funcionario existente = repository.findById(id).orElseThrow(() -> new FuncionarioNaoEncontradoException(id));

        if(repository.existByEmailAndIdNot(dadosAtualizados.getEmail(),id)){
            throw new EmailDuplicadoException(dadosAtualizados.getEmail());
        }

        existente.setNome(dadosAtualizados.getNome());
        existente.setCargo(dadosAtualizados.getCargo());
        existente.setDataAdmissao(dadosAtualizados.getDataAdmissao());
        existente.setEmail(dadosAtualizados.getEmail());
        existente.setSalario(dadosAtualizados.getSalario());

        if(dadosAtualizados.getStatusFuncionario() != null){
            existente.setStatus(dadosAtualizados.getStatusFuncionario());
        }

        return repository.save(existente);
    }

    public void excluir(long id){
        if(!repository.existsById(id)){
            throw new FuncionarioNaoEncontradoException(id);
        }
        repository.deleteById(id);
    }
}