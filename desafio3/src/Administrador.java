public class Administrador extends Usuario {

    public Administrador(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    @Override
    public boolean autenticar(String senha) {
        return matchSenha(senha);
    }

  public void redefinirSenha(String atual, String novaSenha){
        if (matchSenha(atual)) {
            setSenha(novaSenha);
            System.out.println("Senha redefinida com sucesso!");
        } else {
            System.out.println("Senha atual incorreta. Tente novamente.");
        }
  }



}
