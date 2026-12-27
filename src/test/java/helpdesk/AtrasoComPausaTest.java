package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AtrasoComPausaTest {

    Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
    Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
    Expediente expediente = new Expediente();
    Demanda demanda = new Demanda("Impressora parada", "Não imprime", Prioridade.ALTA, ana, LocalDateTime.of(2027, 1, 4, 9, 0));
    LocalDateTime sextaAsDez = LocalDateTime.of(2027, 1, 8, 10, 0);

    @Test
    void pausadaNoPrazoNaoAtrasaEnquantoEspera() {
        demanda.assumir(bruno);
        demanda.pausar(bruno, LocalDateTime.of(2027, 1, 4, 10, 0));   // segunda, dentro do prazo
        assertFalse(demanda.estaAtrasada(expediente, sextaAsDez));
    }

    @Test
    void pausadaDepoisDoPrazoContinuaAtrasada() {
        demanda.assumir(bruno);
        demanda.pausar(bruno, LocalDateTime.of(2027, 1, 5, 10, 0));   // terça, já vencida
        assertTrue(demanda.estaAtrasada(expediente, sextaAsDez));
    }
}