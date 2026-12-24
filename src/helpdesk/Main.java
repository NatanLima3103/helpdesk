package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
        Usuario carla = new Usuario("Carla", "carla@empresa.com", Perfil.TECNICO);
        Demanda demanda = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana);

        try {
            demanda.concluir(bruno);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        demanda.assumir(bruno);

        try {
            demanda.concluir(carla);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        demanda.concluir(bruno);
        System.out.println("Status final: " + demanda.getStatus());
    }
}
