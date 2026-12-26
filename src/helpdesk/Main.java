package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);
        Usuario carla = new Usuario("Carla", "carla@empresa.com", Perfil.TECNICO);

        Demanda impressora = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana);

        ana.inativar();
        carla.inativar();

        try {
            new Demanda("Mouse com defeito", "Botão direito falha", Prioridade.BAIXA, ana);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            impressora.assumir(carla);
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        impressora.assumir(bruno);
        System.out.println(impressora.getStatus() + " | aberta por: " + impressora.getSolicitante().getNome());
    }
}
