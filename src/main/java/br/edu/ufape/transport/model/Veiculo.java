package br.edu.ufape.transport.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Inheritance( strategy = InheritanceType. JOINED)
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    private String placa;
    private String modelo;
    private int capacidade;
}
