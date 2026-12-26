package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ExpedienteTest {

    @Test
    void segundaEhDiaUtil() {
        Expediente expediente = new Expediente();
        assertTrue(expediente.ehDiaUtil(LocalDate.of(2026, 12, 28)));   // ano, mês, dia
    }

    @Test
    void sabadoNaoEhDiaUtil() {
        Expediente expediente = new Expediente();
        assertFalse(expediente.ehDiaUtil(LocalDate.of(2026, 12, 26)));
    }

    @Test
    void domingoNaoEhDiaUtil() {
        Expediente expediente = new Expediente();
        assertFalse(expediente.ehDiaUtil(LocalDate.of(2026, 12, 27)));
    }

    @Test
    void segundaAsDezEstaAberto() {
        Expediente expediente = new Expediente();
        assertTrue(expediente.estaAberto(LocalDateTime.of(2026, 12, 28, 10, 0)));   // ano, mês, dia, hora, minuto
    }

    @Test
    void segundaAsNoveEstaAberto() {
        Expediente expediente = new Expediente();
        assertTrue(expediente.estaAberto(LocalDateTime.of(2026, 12, 28, 9, 0)));
    }

    @Test
    void segundaAsDezesseteEstaFechado() {
        Expediente expediente = new Expediente();
        assertFalse(expediente.estaAberto(LocalDateTime.of(2026, 12, 28, 17, 0)));
    }

    @Test
    void sabadoAsDezEstaFechado() {
        Expediente expediente = new Expediente();
        assertFalse(expediente.estaAberto(LocalDateTime.of(2026, 12, 26, 10, 0)));
    }

    @Test
    void prazoTerminaNoMesmoDia() {
        Expediente expediente = new Expediente();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 28, 9, 0);
        LocalDateTime esperado = LocalDateTime.of(2026, 12, 28, 17, 0);
        assertEquals(esperado, expediente.calcularPrazo(inicio, 8));
    }

    @Test
    void prazoContinuaNoDiaSeguinte() {
        Expediente expediente = new Expediente();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 28, 10, 0);
        LocalDateTime esperado = LocalDateTime.of(2026, 12, 29, 10, 0);
        assertEquals(esperado, expediente.calcularPrazo(inicio, 8));
    }

    @Test
    void prazoPulaFimDeSemana() {
        Expediente expediente = new Expediente();
        LocalDateTime inicio = LocalDateTime.of(2027, 1, 8, 16, 0);      // sexta
        LocalDateTime esperado = LocalDateTime.of(2027, 1, 11, 16, 0);   // segunda
        assertEquals(esperado, expediente.calcularPrazo(inicio, 8));
    }
}