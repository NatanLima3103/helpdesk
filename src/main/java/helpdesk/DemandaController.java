package helpdesk;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
public class DemandaController {

    private CentralDemandas central = new CentralDemandas();
    private Expediente expediente = new Expediente();
    private Usuario carlos = new Usuario("Carlos",
            "carlos@empresa.com",
            Perfil.TECNICO);

    public DemandaController() {
        Usuario ana = new Usuario("Ana",
                "ana@empresa.com",
                Perfil.SOLICITANTE);

        Demanda impressora = new Demanda("Impressora parada",
                "Não imprime desde cedo",
                Prioridade.ALTA, ana,
                LocalDateTime.of(2026, 12, 28, 10, 0));

        Demanda monitor = new Demanda("Monitor piscando",
                "Pisca a cada minuto",
                Prioridade.BAIXA,
                ana,
                LocalDateTime.of(2026, 12 ,28, 11, 0));

        central.registrar(impressora);
        central.registrar(monitor);
    }

    @GetMapping("/demandas")
    public List<DemandaResposta> listar() {
        List<DemandaResposta> respostas = new ArrayList<>();
        for (Demanda demanda : central.listarPara(carlos)) {
            DemandaResposta resposta = new DemandaResposta(demanda.getTitulo(),
                    demanda.getDescricao(),
                    demanda.getPrioridade(),
                    demanda.getStatus(),
                    demanda.getSolicitante().getNome(),
                    demanda.getAbertoEm(),
                    demanda.calcularVencimento(expediente));
            respostas.add(resposta);
        }
        return respostas;
    }
}
