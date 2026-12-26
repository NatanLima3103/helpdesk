package helpdesk;

import java.time.LocalDateTime;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Demanda demanda = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana,
                LocalDateTime.now());

        System.out.println(demanda.getTitulo() + ": " + demanda.getPrioridade().getPrazoHoras() + "h úteis");

        for (Prioridade prioridade : Prioridade.values()) {
            System.out.println(prioridade + " = " + prioridade.getPrazoHoras() + "h");
        }
    }
}
