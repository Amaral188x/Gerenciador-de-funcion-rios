package com.empresa.rh.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.rh.model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario,Long>{

    List<Funcionario> findByNomeContaingIgnoreCase(String nome);

    boolean existByEmailAndIdNot(String email, long id);
    boolean existByEmail(String email);
    
}
