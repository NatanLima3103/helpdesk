package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PausaTest {

    Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
    Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
    Expediente expediente = new Expediente();
    Demanda demanda = new Demanda("Impressora parada", "Não imprime", Prioridade.ALTA, ana, LocalDateTime.of(2027, 1, 4, 9, 0));

    @Test
    void semPausaFicaZero() {
        assertEquals(0, demanda.getMinutosPausados());
    }

    @Test
    void contaUmaPausa() {
        demanda.assumir(bruno);
        demanda.pausar(bruno, LocalDateTime.of(2027, 1, 4, 10, 0));
        demanda.retomar(bruno, LocalDateTime.of(2027, 1, 4, 12, 0), expediente);
        assertEquals(120, demanda.getMinutosPausados());
    }

    @Test
    void somaDuasPausas() {
        demanda.assumir(bruno);
        demanda.pausar(bruno, LocalDateTime.of(2027, 1, 4, 10, 0));
        demanda.retomar(bruno, LocalDateTime.of(2027, 1, 4, 12, 0), expediente);
        demanda.pausar(bruno, LocalDateTime.of(2027, 1, 4, 14, 0));
        demanda.retomar(bruno, LocalDateTime.of(2027, 1, 4, 15, 0), expediente);
        assertEquals(180, demanda.getMinutosPausados());
    }
}