package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ContagemTest {

    Expediente expediente = new Expediente();

    @Test
    void contaNoMesmoDia() {
        LocalDateTime inicio = LocalDateTime.of(2027, 1, 4, 10, 0);
        LocalDateTime fim = LocalDateTime.of(2027, 1, 4, 12, 0);
        assertEquals(120, expediente.contarMinutosUteis(inicio, fim));
    }

    @Test
    void naoContaDeNoite() {
        LocalDateTime inicio = LocalDateTime.of(2027, 1, 4, 16, 0);
        LocalDateTime fim = LocalDateTime.of(2027, 1, 5, 10, 0);
        assertEquals(120, expediente.contarMinutosUteis(inicio, fim));
    }

    @Test
    void naoContaFimDeSemana() {
        LocalDateTime inicio = LocalDateTime.of(2027, 1, 9, 10, 0);
        LocalDateTime fim = LocalDateTime.of(2027, 1, 10, 15, 0);
        assertEquals(0, expediente.contarMinutosUteis(inicio, fim));
    }
}