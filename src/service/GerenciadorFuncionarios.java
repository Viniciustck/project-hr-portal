package service;

import model.*;
import enums.TipoFuncionario;
import util.Validador;
import java.util.*;

public class GerenciadorFuncionarios {
    private Map<String, Funcionario> funcionarios;
    private int contadorId;

    public GerenciadorFuncionarios() {
        this.funcionarios = new HashMap<>();
        this.contadorId = 1;
    }

    private String gerarId() {
        return String.format("F%03d", contadorId++);
    }

    public Funcionario criarFuncionario(TipoFuncionario tipo, String nome) {
        if (!Validador.validarNome(nome)) {
            throw new IllegalArgumentException("Nome inválido! Deve ter no mínimo 3 caracteres.");
        }

        String id = gerarId();
        Funcionario funcionario;

        switch (tipo) {
            case GERENTE:
                funcionario = new Gerente(id, nome);
                break;
            case COORDENADOR:
                funcionario = new Coordenador(id, nome);
                break;
            case ANALISTA:
                funcionario = new Analista(id, nome);
                break;
            case ASSISTENTE:
                funcionario = new Assistente(id, nome);
                break;
            case ESTAGIARIO:
                funcionario = new Estagiario(id, nome);
                break;
            default:
                throw new IllegalArgumentException("Tipo de funcionário inválido!");
        }

        funcionarios.put(id, funcionario);
        return funcionario;
    }

    public Funcionario buscarPorId(String id) {
        Funcionario funcionario = funcionarios.get(id);
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionário com ID " + id + " não encontrado!");
        }
        return funcionario;
    }

    public List<Funcionario> listarTodos() {
        return new ArrayList<>(funcionarios.values());
    }

    public boolean remover(String id) {
        if (funcionarios.remove(id) != null) {
            return true;
        }
        throw new IllegalArgumentException("Funcionário com ID " + id + " não encontrado!");
    }

    public boolean existeId(String id) {
        return funcionarios.containsKey(id);
    }
}
