package com.empresa.rh.exception; // Pacote da camada de exceções

// Exceção lançada quando um funcionário com o ID informado não existe
public class FuncionarioNaoEncontradoException extends RuntimeException {

    public FuncionarioNaoEncontradoException(Long id) {
        super("Funcionário não encontrado com ID: " + id); // Envia mensagem de erro para a superclasse
    }
}