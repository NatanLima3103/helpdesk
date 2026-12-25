package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario davi = new Usuario("Davi", "davi@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);

        CentralDemandas central = new CentralDemandas();
        central.registrar(new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana));
        central.registrar(new Demanda("Sem internet", "Wi-Fi caiu na sala 2", Prioridade.ALTA, davi));
        central.registrar(new Demanda("Mouse com defeito", "Botão direito falha", Prioridade.BAIXA, ana));

        System.out.println("Ana vê " + central.listarPara(ana).size());
        for (Demanda demanda : central.listarPara(ana)) {
            System.out.println("- " + demanda.getTitulo());
        }
        System.out.println("Davi vê " + central.listarPara(davi).size());
        System.out.println("Bruno vê " + central.listarPara(bruno).size());
    }
}
