package helpdesk;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class Expediente {

    public boolean ehDiaUtil(LocalDate data) {
        DayOfWeek dia = data.getDayOfWeek();
        if (dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY) {
            return false;
        }
        return true;
    }
}
