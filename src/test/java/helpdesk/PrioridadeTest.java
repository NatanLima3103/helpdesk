package helpdesk;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrioridadeTest {

    @Test
    void altaTemPrazoDeOitoHoras() {
        assertEquals(8, Prioridade.ALTA.getPrazoHoras());   // esperado, obtido
    }

    @Test
    void mediaTemPrazoDeVinteEQuatroHoras() {
        assertEquals(24, Prioridade.MEDIA.getPrazoHoras());
    }

    @Test
    void baixaTemPrazoDeQuarentaHoras() {
        assertEquals(40, Prioridade.BAIXA.getPrazoHoras());
    }
}