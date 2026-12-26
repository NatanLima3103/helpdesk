package helpdesk;

public class Usuario {

    private String nome;
    private String email;
    private Perfil perfil;
    private boolean ativo;

    public Usuario(String nome,
                   String email,
                   Perfil perfil) {
        this.nome = nome;
        this.email = email;
        this.perfil = perfil;
        this.ativo = true;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void inativar() {
        ativo = false;
    }

}
