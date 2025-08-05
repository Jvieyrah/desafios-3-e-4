import java.util.ArrayList;
import java.util.Scanner;

final public class Menu {

  private ArrayList<Conta> contas = new ArrayList<>();
  private Scanner scanner = new Scanner(System.in);

  public Menu() {
    // Inicializa o menu com algumas contas
    Conta conta1 = new Conta("João", "12345-6", 1000.0);
    Conta conta2 = new Conta("Maria", "65432-1", 500.0);
    contas.add(conta1);
    contas.add(conta2);
  }

  public void exibirMenu() {
    boolean run = true;
    while (run) {
      System.out.println("\nSelecione uma opção:");
      System.out.println("2. Criar conta");
      System.out.println("3. Depositar");
      System.out.println("4. Sacar");
      System.out.println("5. Transferir");
      System.out.println("6. Pagar");
      System.out.println("7. Sair");

      try {
        int opcao = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer após ler o número

        switch (opcao) {
          case 2:
            criarConta();
            break;
          case 3:
            depositar();
            break;
          case 4:
            sacar();
            break;
          case 5:
            transferir();
            break;
          case 6:
            pagar();
            break;
          case 7:
            System.out.println("Saindo do menu...");
            run = false;
            break;
          default:
            System.out.println("Opção inválida! Tente novamente.");
        }
      } catch (java.util.InputMismatchException e) {
        System.out.println("Entrada inválida. Por favor, digite um número.");
        scanner.next();
      }
    }
    scanner.close();
  }

  private void criarConta() {
    System.out.print("Digite o nome do titular: ");
    String titular = scanner.nextLine();
    System.out.print("Digite o número da conta: ");
    String numero = scanner.nextLine();

    double saldoInicial = 0;
    try {
      System.out.print("Digite o saldo inicial: ");
      saldoInicial = scanner.nextDouble();
      scanner.nextLine();
    } catch (java.util.InputMismatchException e) {
      System.out.println("Saldo inicial inválido. A conta será criada com saldo 0.");
      scanner.nextLine();
    }

    Conta novaConta = new Conta(titular, numero, saldoInicial);
    contas.add(novaConta);
    System.out.println("Conta criada com sucesso!");
  }

  private Conta buscarContaPorNumero() {
    System.out.print("Digite uma conta na lista de contas: ");
    for (Conta c : contas) {
      System.out.println("Titular: " + c.getTitular() + ", Número: " + c.getNumero());
    }
    String numeroConta = scanner.nextLine();

    for (Conta c : contas) {
      if (c.getNumero().equals(numeroConta)) {
        return c;
      }
    }
    return null;
  }

  private void depositar() {
    Conta contaSelecionada = buscarContaPorNumero();
    if (contaSelecionada == null) {
      System.out.println("Conta não encontrada!");
      return;
    }

    System.out.println("Saldo atual: " + contaSelecionada.getSaldo());
    double valorDeposito = 0;
    try {
      System.out.print("Digite o valor a depositar: ");
      valorDeposito = scanner.nextDouble();
      scanner.nextLine();
    } catch (java.util.InputMismatchException e) {
      System.out.println("Valor inválido. Operação cancelada.");
      scanner.nextLine();
      return;
    }

    String resultado = contaSelecionada.depositar(valorDeposito);
    System.out.println(resultado);
  }

  private void sacar() {
    Conta contaSelecionada = buscarContaPorNumero();
    if (contaSelecionada == null) {
      System.out.println("Conta não encontrada!");
      return;
    }

    System.out.println("Saldo atual: " + contaSelecionada.getSaldo());
    double valorSaque = 0;
    try {
      System.out.print("Digite o valor a sacar: ");
      valorSaque = scanner.nextDouble();
      scanner.nextLine();
    } catch (java.util.InputMismatchException e) {
      System.out.println("Valor inválido. Operação cancelada.");
      scanner.nextLine();
      return;
    }

    String resultado = contaSelecionada.sacar(valorSaque);
    System.out.println(resultado);
  }

  private void transferir() {
    System.out.println("Conta de origem:");
    Conta contaSelecionada = buscarContaPorNumero();
    if (contaSelecionada == null) {
      System.out.println("Conta não encontrada!");
      return;
    }

    System.out.println("Conta de destino:");
    Conta contaDestino = buscarContaPorNumero();
    if (contaDestino == null) {
      System.out.println("Conta de destino não encontrada!");
      return;
    }

    if (contaSelecionada.getNumero().equals(contaDestino.getNumero())) {
      System.out.println("Não é possível transferir para a mesma conta.");
      return;
    }

    double valorTransferencia = 0;
    try {
      System.out.print("Digite o valor a transferir: ");
      valorTransferencia = scanner.nextDouble();
      scanner.nextLine();
    } catch (java.util.InputMismatchException e) {
      System.out.println("Valor inválido. Operação cancelada.");
      scanner.nextLine();
      return;
    }

    String resultado = contaSelecionada.transferir(valorTransferencia, contaDestino);
    System.out.println(resultado);
  }

  private void pagar() {
    Conta contaSelecionada = buscarContaPorNumero();
    if (contaSelecionada == null) {
      System.out.println("Conta não encontrada!");
      return;
    }

    System.out.println("Saldo atual: " + contaSelecionada.getSaldo());
    double valorPagamento = 0;
    try {
      System.out.print("Digite o valor a pagar: ");
      valorPagamento = scanner.nextDouble();
      scanner.nextLine();
    } catch (java.util.InputMismatchException e) {
      System.out.println("Valor inválido. Operação cancelada.");
      scanner.nextLine();
      return;
    }

    String resultado = contaSelecionada.pagar(valorPagamento);
    System.out.println(resultado);
  }
}