package helpdesk;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Expediente {

    public boolean ehDiaUtil(LocalDate data) {
        DayOfWeek dia = data.getDayOfWeek();
        if (dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY) {
            return false;
        }
        return true;
    }

    public boolean estaAberto(LocalDateTime momento) {
        if (!ehDiaUtil(momento.toLocalDate())) {
            return false;
        }
        int hora = momento.getHour();

        if (hora >= 9 && hora < 17) {
            return true;
        }
        return false;
    }

    public LocalDateTime calcularPrazo(LocalDateTime inicio, int horas) {
        LocalDateTime atual = inicio;
        int minutosRestantes = horas * 60;

        while(minutosRestantes > 0) {
            if (estaAberto(atual)) {
                minutosRestantes --;
            }
            atual = atual.plusMinutes(1);
        }
        return atual;
    }

    public int contarMinutosUteis(LocalDateTime inicio, LocalDateTime fim) {
        LocalDateTime atual = inicio;
        int minutos = 0;

        while (atual.isBefore(fim)) {
            if (estaAberto(atual)) {
                minutos++;
            }
            atual = atual.plusMinutes(1);
        }

        return minutos;
    }
}
