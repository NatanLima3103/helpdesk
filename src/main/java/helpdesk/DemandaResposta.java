package helpdesk;

import java.time.LocalDateTime;

public record DemandaResposta(String titulo,
                              String descricao,
                              Prioridade prioridade,
                              Status status,
                              String solicitante,
                              LocalDateTime abertoEm,
                              LocalDateTime vencimento)
{
}
