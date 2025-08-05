public class Sistema {
 public  Administrador admin;

  public Sistema(Administrador admin) {
      this.admin = admin;
  }
  public void iniciar() {
      System.out.println("Sistema iniciado com o administrador: " + admin.nome);
      admin.exibirUsuario();
      String senhaAtual = "senha123"; // Exemplo de senha atual
      String novaSenha = "Senha4567"; // Exemplo de nova senha
      if (SegurancaUtils.validarSenhaForte(novaSenha)) {
          admin.redefinirSenha(senhaAtual, novaSenha);
      } else {
          System.out.println("A nova senha não atende aos requisitos de segurança.");
      }

      // Exemplo de autenticação
      String senhaParaAutenticar = "senha123"; // Exemplo de senha para autenticação
      if (admin.autenticar(senhaParaAutenticar)) {
          System.out.println("Autenticação bem-sucedida!");
      } else {
          System.out.println("Falha na autenticação com a senha original. Verifique a senha.");
      }

    String novaSenhaParaAutenticar = "Senha4567";
      if (admin.autenticar(novaSenhaParaAutenticar)) {
          System.out.println("Autenticação bem-sucedida com a nova senha!");
      } else {
          System.out.println("Falha na autenticação com a nova senha. Verifique a senha.");
      }
  }

}
