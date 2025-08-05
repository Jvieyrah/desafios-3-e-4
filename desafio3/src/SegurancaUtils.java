public final class SegurancaUtils {

  //		Um método public static boolean validarSenhaForte(String senha) que retorna true se a senha tiver mais de 8 caracteres e pelo menos um número.
  public static boolean validarSenhaForte(String senha){
    if (senha == null || senha.length() <= 8) {
      System.out.println("Senha deve ter mais de 8 caracteres. " + senha.length() + " caracteres encontrados.");
      return false;

    }

    boolean temNumero = false;
    for (char c : senha.toCharArray()) {
      if (Character.isDigit(c)) {
        temNumero = true;
        break;
      }
    }
    System.out.println("Senha atende aos requisitos de segurança? " + temNumero );

    return temNumero;

  }

}
