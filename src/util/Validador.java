package util;

import java.time.LocalTime;

public class Validador {
    private static final LocalTime HORARIO_MINIMO_ENTRADA = LocalTime.of(6, 0);
    private static final LocalTime HORARIO_MAXIMO_SAIDA = LocalTime.of(22, 0);

    public static boolean validarHorarioEntrada(LocalTime hora) {
        return hora.compareTo(HORARIO_MINIMO_ENTRADA) >= 0;
    }

    public static boolean validarHorarioSaida(LocalTime hora) {
        return hora.compareTo(HORARIO_MAXIMO_SAIDA) <= 0;
    }

    public static boolean validarSequenciaHorarios(LocalTime entrada, LocalTime saida) {
        return saida.isAfter(entrada);
    }

    public static boolean validarLimiteHorasExtras(double horasExtras, int limite) {
        return horasExtras <= limite;
    }

    public static boolean validarNome(String nome) {
        return nome != null && nome.trim().length() >= 3;
    }
}
