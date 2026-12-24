package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Demanda demanda = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana);

        System.out.println(demanda.getTitulo() + " | " + demanda.getPrioridade() + " | " + demanda.getStatus());
        System.out.println("Descrição: " + demanda.getDescricao());
        System.out.println("Aberta por: " + demanda.getSolicitante().getNome());
    }
}
