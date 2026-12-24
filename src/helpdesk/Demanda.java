package helpdesk;

public class Demanda {

    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private Usuario solicitante;
    private Usuario responsavel;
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

    public Usuario getResponsavel() {
        return responsavel;
    }

    public Status getStatus() {
        return status;
    }

    public void assumir(Usuario tecnico) {
        if (tecnico.getPerfil() != Perfil.TECNICO) {
            throw new IllegalStateException("Só técnico pode assumir demanda");
        }
        if (getStatus() != Status.ABERTA) {
            throw new IllegalStateException("Só demanda aberta pode ser assumida");
        }
        responsavel = tecnico;
        status = Status.EM_ANDAMENTO;
    }
}
