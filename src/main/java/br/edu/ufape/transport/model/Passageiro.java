package br.edu.ufape.transport.model;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public class Passageiro extends Pessoa{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    private double saldo;
    private List<Integer> avaliacoes;


}
