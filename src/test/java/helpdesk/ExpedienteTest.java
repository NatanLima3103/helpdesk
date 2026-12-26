package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpedienteTest {

    @Test
    void segundaEhDiaUtil() {
        Expediente expediente = new Expediente();
        assertTrue(expediente.ehDiaUtil(LocalDate.of(2026, 12, 28)));   // ano, mês, dia
    }
}