package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AtrasoTest {

    Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
    Expediente expediente = new Expediente();
    LocalDateTime segundaAsNove = LocalDateTime.of(2027, 1, 4, 9, 0);
    Demanda demanda = new Demanda("Impressora parada", "Não imprime", Prioridade.ALTA, ana, segundaAsNove);

    @Test
    void dentroDoPrazoNaoEstaAtrasada() {
        assertFalse(demanda.estaAtrasada(expediente, LocalDateTime.of(2027, 1, 4, 15, 0)));
    }

    @Test
    void naHoraExataNaoEstaAtrasada() {
        assertFalse(demanda.estaAtrasada(expediente, LocalDateTime.of(2027, 1, 4, 17, 0)));
    }

    @Test
    void depoisDoPrazoEstaAtrasada() {
        assertTrue(demanda.estaAtrasada(expediente, LocalDateTime.of(2027, 1, 5, 9, 0)));
    }

    @Test
    void encerradaNaoEstaAtrasada() {
        demanda.cancelar(ana, "Voltou a funcionar");
        assertFalse(demanda.estaAtrasada(expediente, LocalDateTime.of(2027, 1, 5, 9, 0)));
    }
}