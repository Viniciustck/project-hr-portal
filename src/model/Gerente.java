package model;

import enums.TipoFuncionario;

public class Gerente extends Funcionario {
    public Gerente(String id, String nome) {
        super(id, nome, TipoFuncionario.GERENTE);
    }
}
