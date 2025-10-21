package br.edu.ufape.transport.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Pessoa {
    public String name;
    public String cpf;
    public String telefone;

    public int avaliar(){
    return 1;
    }

}
