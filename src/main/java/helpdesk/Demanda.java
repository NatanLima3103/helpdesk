package helpdesk;

import java.time.LocalDateTime;

public class Demanda {

    private String titulo;
    private String descricao;
    private String motivoCancelamento;
    private int minutosPausados;
    private Prioridade prioridade;
    private Usuario solicitante;
    private Usuario responsavel;
    private Status status;
    private LocalDateTime abertoEm;
    private LocalDateTime pausadoEm;

    private void exigirResponsavel(Usuario usuario, String acao) {
        if (usuario != responsavel) {
            throw new IllegalStateException("Só o responsável pode " + acao);
        }
    }

    public Demanda(String titulo,
                   String descricao,
                   Prioridade prioridade,
                   Usuario solicitante,
                   LocalDateTime abertoEm) {
        if (!solicitante.isAtivo()) {
            throw new IllegalStateException("Usuário inativo não pode abrir demanda");
        }
        this.titulo = titulo;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.prioridade = prioridade;
        this.status = Status.ABERTA;
        this.abertoEm = abertoEm;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getMotivoCancelamento() {
        return motivoCancelamento;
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

    public int getMinutosPausados() {
        return minutosPausados;
    }

    public LocalDateTime getAbertoEm() {
        return abertoEm;
    }

    public void assumir(Usuario tecnico) {
        if (tecnico.getPerfil() != Perfil.TECNICO) {
            throw new IllegalStateException("Só técnico pode assumir demanda");
        }
        if (!tecnico.isAtivo()) {
            throw new IllegalStateException("Usuário inativo não pode assumir demanda");
        }
        if (getStatus() != Status.ABERTA) {
            throw new IllegalStateException("Só demanda aberta pode ser assumida");
        }
        responsavel = tecnico;
        status = Status.EM_ANDAMENTO;
    }

    public void concluir(Usuario usuario) {
        if (status != Status.EM_ANDAMENTO) {
            throw new IllegalStateException("Só demanda em andamento pode ser concluída");
        }
        exigirResponsavel(usuario, "concluir");
        status = Status.CONCLUIDA;
    }

    public void cancelar(Usuario usuario, String motivo) {
        if (estaEncerrada()) {
            throw new IllegalStateException("Demanda encerrada não pode ser cancelada");
        }
        if (usuario != solicitante) {
            throw new IllegalStateException("Só o solicitante pode cancelar");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalStateException("Informe o motivo do cancelamento");
        }
        this.motivoCancelamento = motivo;
        status = Status.CANCELADA;
    }

    public void pausar(Usuario usuario, LocalDateTime agora) {
        if (status != Status.EM_ANDAMENTO) {
            throw new IllegalStateException("Só demanda em andamento pode ser pausada");
        }
        exigirResponsavel(usuario, "pausar");
        pausadoEm = agora;
        status = Status.AGUARDANDO_USUARIO;
    }

    public void retomar(Usuario usuario, LocalDateTime agora, Expediente expediente) {
        if (status != Status.AGUARDANDO_USUARIO) {
            throw new IllegalStateException("Só demanda pausada pode ser retomada");
        }
        exigirResponsavel(usuario, "retomar");
        minutosPausados += expediente.contarMinutosUteis(pausadoEm, agora);
        status = Status.EM_ANDAMENTO;
    }

    public LocalDateTime calcularVencimento(Expediente expediente) {
        int minutos = prioridade.getPrazoHoras() * 60 + minutosPausados;
        return expediente.somarMinutosUteis(abertoEm, minutos);
    }

    public boolean estaEncerrada() {
        if (status == Status.CONCLUIDA || status == Status.CANCELADA) {
            return true;
        }
        return false;
    }

    public boolean estaAtrasada(Expediente expediente, LocalDateTime agora) {
        if (estaEncerrada()) {
            return false;
        }
        if (status == Status.AGUARDANDO_USUARIO) {
            agora = pausadoEm;
        }
        LocalDateTime vencimento = calcularVencimento(expediente);
        if (agora.isAfter(vencimento)) {
            return true;
        }
        return false;
    }
}
