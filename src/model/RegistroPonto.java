package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class RegistroPonto {
    private LocalDate data;
    private LocalTime horaEntrada;
    private LocalTime horaSaida;
    private double horasTrabalhadas;
    private double horasExtras;

    private static final int HORA_ALMOCO = 1;
    private static final int JORNADA_PADRAO = 8;

    public RegistroPonto(LocalDate data, LocalTime horaEntrada, LocalTime horaSaida) {
        this.data = data;
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;
        calcularHoras();
    }

    private void calcularHoras() {
        long minutosTrabalhados = Duration.between(horaEntrada, horaSaida).toMinutes();
        double horasTotais = minutosTrabalhados / 60.0;

        // Desconta uma hora de almoço (padrão)
        this.horasTrabalhadas = horasTotais - HORA_ALMOCO;
        if (this.horasTrabalhadas < 0) {
            this.horasTrabalhadas = 0;
        }

        if (this.horasTrabalhadas > JORNADA_PADRAO) {
            this.horasExtras = this.horasTrabalhadas - JORNADA_PADRAO;
        } else {
            this.horasExtras = 0;
        }
    }

    public java.time.LocalDate getData() { return data; }
    public LocalTime getHoraEntrada() { return horaEntrada; }
    public LocalTime getHoraSaida() { return horaSaida; }
    public double getHorasTrabalhadas() { return horasTrabalhadas; }
    public double getHorasExtras() { return horasExtras; }

    @Override
    public String toString() {
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

        return String.format("Data: %s | Entrada: %s | Saída: %s | Trabalhadas: %.1fh | Extras: %.1fh",
                data.format(formatoData),
                horaEntrada.format(formatoHora),
                horaSaida.format(formatoHora),
                horasTrabalhadas,
                horasExtras);
    }
}
