package helpdesk;

public class Demanda {

    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private Usuario solicitante;
    private Status status;

    public Demanda(String titulo,
                   String descricao,
                   Prioridade prioridade,
                   Usuario solicitante) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.prioridade = prioridade;
        this.status = Status.ABERTA;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public Status getStatus() {
        return status;
    }
}
