package helpdesk;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DemandaTest {

    Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
    Expediente expediente = new Expediente();
    LocalDateTime segundaAsNove = LocalDateTime.of(2027, 1, 4, 9, 0);

    @Test
    void altaVenceNoMesmoDia() {
        Demanda demanda = new Demanda("Impressora parada", "Não imprime", Prioridade.ALTA, ana, segundaAsNove);
        assertEquals(LocalDateTime.of(2027, 1, 4, 17, 0), demanda.calcularVencimento(expediente));
    }

    @Test
    void mediaVenceNaQuarta() {
        Demanda demanda = new Demanda("Mouse com defeito", "Botão falha", Prioridade.MEDIA, ana, segundaAsNove);
        assertEquals(LocalDateTime.of(2027, 1, 6, 17, 0), demanda.calcularVencimento(expediente));
    }

    @Test
    void baixaVenceNaSexta() {
        Demanda demanda = new Demanda("Trocar cadeira", "Rodinha quebrada", Prioridade.BAIXA, ana, segundaAsNove);
        assertEquals(LocalDateTime.of(2027, 1, 8, 17, 0), demanda.calcularVencimento(expediente));
    }
}