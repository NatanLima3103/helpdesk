package helpdesk;

public class Main {

    public static void main() {
        Usuario ana = new Usuario("Ana", "ana@empresa.com", Perfil.SOLICITANTE);
        Usuario bruno = new Usuario("Bruno", "bruno@empresa.com", Perfil.TECNICO);

        System.out.println(ana.getNome() + " | " + ana.getEmail() + " | " + ana.getPerfil() + " | ativo: " + ana.isAtivo());
        System.out.println(bruno.getNome() + " | " + bruno.getEmail() + " | " + bruno.getPerfil() + " | ativo: " + bruno.isAtivo());

        bruno.inativar();
        System.out.println(bruno.getNome() + " | ativo: " + bruno.isAtivo());
    }
}
