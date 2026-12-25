package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
        Demanda demanda = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana);
        demanda.assumir(bruno);

        try {
            demanda.retomar(bruno);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        demanda.pausar(bruno);
        System.out.println("Pausou: " + demanda.getStatus());

        try {
            demanda.concluir(bruno);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            demanda.retomar(ana);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        demanda.retomar(bruno);
        System.out.println("Retomou: " + demanda.getStatus());
    }
}
