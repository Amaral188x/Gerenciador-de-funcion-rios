package com.empresa.rh.model;

import jakarta.persistence.*; 
import java.math.BigDecimal; 
import java.time.LocalDate;

@Entity 
@Table (name = "funcionarios")
public class Funcionario {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 120)
    private String cargo;

    @Column(nullable = false, precision = 10, length = 2)
    private BigDecimal salario;

    @Column (name = "Data_Demissao", nullable = false)
    private LocalDate dataAdmissao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private StatusFuncionario status = StatusFuncionario.ATIVO;

    public Funcionario(String nome, String email, String cargo, BigDecimal salario, LocalDate dataAdmissao) {
        this.nome = nome; 
        this.email = email; 
        this.cargo = cargo; 
        this.salario = salario; 
        this.dataAdmissao = dataAdmissao;
        this.status = StatusFuncionario.ATIVO; 
    }
    //getters

    public Long getId(){
        return this.id;
    }
    public StatusFuncionario getStatusFuncionario(){
        return this.getStatusFuncionario();
    }

    public LocalDate getDataAdmissao(){
        return this.dataAdmissao;
    }

    public BigDecimal getSalario(){
        return this.salario;
    }

    public String getCargo(){
        return this.cargo;
    }

    public String getEmail(){
        return this.email;
    }
    public String getNome(){
        return this.nome;
    }

    //setters

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setCargo(String cargo){
        this.cargo = cargo;
    }

    public void setSalario(BigDecimal salario){
        this.salario = salario;
    }

    public void setDataAdmissao(LocalDate data){
        this.dataAdmissao = data;
    }

    public void setStatus(StatusFuncionario status){
        this.status = status;
    }

}
