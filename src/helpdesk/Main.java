package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
        Demanda demanda = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana);

        try {
            demanda.cancelar(bruno, "Não quero atender");
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            demanda.cancelar(ana, "  ");
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        demanda.cancelar(ana, "Voltou a funcionar");
        System.out.println(demanda.getStatus() + " | motivo: " + demanda.getMotivoCancelamento());

        try {
            demanda.cancelar(ana, "Cancelar de novo");
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
