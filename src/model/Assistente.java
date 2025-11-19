package model;

import enums.TipoFuncionario;

public class Assistente extends Funcionario {
    public Assistente(String id, String nome) {
        super(id, nome, TipoFuncionario.ASSISTENTE);
    }
}
