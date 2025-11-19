package model;

import enums.TipoFuncionario;

public class Coordenador extends Funcionario {
    public Coordenador(String id, String nome) {
        super(id, nome, TipoFuncionario.COORDENADOR);
    }
}
