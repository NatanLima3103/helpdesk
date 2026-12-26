package helpdesk;

public enum Prioridade {

    ALTA(8), MEDIA(24), BAIXA(40);

    private final int prazoHoras;

    Prioridade(int prazoHoras) {
        this.prazoHoras = prazoHoras;
    }

    public int getPrazoHoras() {
        return prazoHoras;
    }
}
