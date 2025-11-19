package model;

import enums.TipoFuncionario;

public class Analista extends Funcionario {
    public Analista(String id, String nome) {
        super(id, nome, TipoFuncionario.ANALISTA);
    }
}
