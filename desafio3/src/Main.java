//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    System.out.printf("desafio3");
    // Criação de um administrador
    Administrador admin = new Administrador("João Silva", "email@email.com", "senha123");

    // Criação do sistema com o administrador
    Sistema sistema = new Sistema(admin);
    // Início do sistema
    sistema.iniciar();




  }
}