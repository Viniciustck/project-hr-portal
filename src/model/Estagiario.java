package model;

import enums.TipoFuncionario;

public class Estagiario extends Funcionario {
    public Estagiario(String id, String nome) {
        super(id, nome, TipoFuncionario.ESTAGIARIO);
    }
}
