package service;

import model.Funcionario;
import model.RegistroPonto;
import util.Validador;
import java.time.LocalDate;
import java.time.LocalTime;

public class GerenciadorPonto {
    private GerenciadorFuncionarios gerenciadorFunc;

    public GerenciadorPonto(GerenciadorFuncionarios gerenciadorFunc) {
        this.gerenciadorFunc = gerenciadorFunc;
    }

    public void registrarPonto(String idFuncionario, LocalDate data,
                               LocalTime entrada, LocalTime saida) {

        Funcionario funcionario = gerenciadorFunc.buscarPorId(idFuncionario);

        if (!funcionario.batePonto()) {
            throw new IllegalArgumentException(
                    "Funcionários do tipo " + funcionario.getTipo().getDescricao() +
                            " não registram ponto!");
        }

        if (!Validador.validarHorarioEntrada(entrada)) {
            throw new IllegalArgumentException(
                    "Horário de entrada inválido! Deve ser a partir das 06:00.");
        }

        if (!Validador.validarHorarioSaida(saida)) {
            throw new IllegalArgumentException(
                    "Horário de saída inválido! Deve ser até às 22:00.");
        }

        if (!Validador.validarSequenciaHorarios(entrada, saida)) {
            throw new IllegalArgumentException(
                    "Horário de saída deve ser posterior ao horário de entrada!");
        }

        RegistroPonto registro = new RegistroPonto(data, entrada, saida);

        if (!Validador.validarLimiteHorasExtras(
                registro.getHorasExtras(),
                funcionario.getLimiteHorasExtras())) {
            throw new IllegalArgumentException(
                    String.format("Horas extras (%.1fh) excedem o limite de %dh para %s!",
                            registro.getHorasExtras(),
                            funcionario.getLimiteHorasExtras(),
                            funcionario.getTipo().getDescricao()));
        }

        funcionario.adicionarRegistro(registro);

        System.out.println("\n✓ Ponto registrado com sucesso!");
        System.out.println(registro);
    }
}
