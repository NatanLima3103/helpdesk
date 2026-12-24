package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
        Demanda demanda = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana);

        try {
            demanda.assumir(ana);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        demanda.assumir(bruno);
        System.out.println(demanda.getStatus() + " | responsável: " + demanda.getResponsavel().getNome());

        try {
            demanda.assumir(bruno);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
