package model;

import enums.TipoFuncionario;
import java.util.ArrayList;
import java.util.List;

public abstract class Funcionario {
    protected String id;
    protected String nome;
    protected TipoFuncionario tipo;
    protected List<RegistroPonto> registrosPonto;

    protected Funcionario(String id, String nome, TipoFuncionario tipo) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.registrosPonto = new ArrayList<>();
    }

    public void adicionarRegistro(RegistroPonto registro) {
        this.registrosPonto.add(registro);
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public TipoFuncionario getTipo() { return tipo; }
    public List<RegistroPonto> getRegistrosPonto() { return registrosPonto; }

    public boolean batePonto() { return tipo.batePonto(); }
    public int getLimiteHorasExtras() { return tipo.getLimiteHorasExtras(); }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Tipo: " + tipo.getDescricao();
    }
}
