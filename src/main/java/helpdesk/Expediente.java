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
}
