package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VencimentoComPausaTest {

    Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
    Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
    Expediente expediente = new Expediente();
    Demanda demanda = new Demanda("Impressora parada", "Não imprime", Prioridade.ALTA, ana, LocalDateTime.of(2027, 1, 4, 9, 0));

    @Test
    void semPausaVenceNoMesmoDia() {
        assertEquals(LocalDateTime.of(2027, 1, 4, 17, 0), demanda.calcularVencimento(expediente));
    }

    @Test
    void pausaDeDuasHorasEmpurraOVencimento() {
        demanda.assumir(bruno);
        demanda.pausar(bruno, LocalDateTime.of(2027, 1, 4, 10, 0));
        demanda.retomar(bruno, LocalDateTime.of(2027, 1, 4, 12, 0), expediente);
        assertEquals(LocalDateTime.of(2027, 1, 5, 11, 0), demanda.calcularVencimento(expediente));
    }
}