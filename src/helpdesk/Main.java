package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario davi = new Usuario("Davi", "davi@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);

        Demanda impressora = new Demanda("Impressora parada", "Não imprime desde cedo", Prioridade.ALTA, ana);
        Demanda internet = new Demanda("Sem internet", "Wi-Fi caiu na sala 2", Prioridade.ALTA, davi);
        Demanda mouse = new Demanda("Mouse com defeito", "Botão direito falha", Prioridade.BAIXA, ana);

        CentralDemandas central = new CentralDemandas();
        central.registrar(impressora);
        central.registrar(internet);
        central.registrar(mouse);

        impressora.assumir(bruno);

        System.out.println("Ana, abertas: " + central.listarPorStatus(ana, Status.ABERTA).size());
        System.out.println("Bruno, abertas: " + central.listarPorStatus(bruno, Status.ABERTA).size());
        System.out.println("Bruno, em andamento: " + central.listarPorStatus(bruno, Status.EM_ANDAMENTO).size());
        System.out.println("Davi, em andamento: " + central.listarPorStatus(davi, Status.EM_ANDAMENTO).size());
    }
}
