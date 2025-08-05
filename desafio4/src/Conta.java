public class Conta {
  private String titular;
  private String numero;
  private double saldo;

  private static double taxaServico = 0.5;

  public Conta(String titular, String numero, double saldoInicial) {
    this.titular = titular;
    this.numero = numero;
    if (saldoInicial >= 0.5) {
      this.saldo = saldoInicial;
    } else {
      this.saldo = 0.5; // Se o saldo inicial for negativo, define como zero
    }
  }

  public String getSaldo() {
    return String.format(" - Saldo atual: R$ %.2f", this.saldo);
  }
  public String getTitular() {
    return this.titular;
  }
  public String getNumero() {
    return this.numero;
  }

  public String depositar(double valor) {
    if (valor > 0.5) {
      this.saldo += valor - taxaServico;
      return String.format("Depósito de R$ %.2f realizado com sucesso!", valor)
      + getSaldo();
    } else {
      return "Valor de depósito inválido!";
    }
  }

  public String sacar(double valor) {
    if (valor > 0.5 && valor <= this.saldo + taxaServico) {
      this.saldo -= valor + taxaServico;
      return String.format("Saque de R$ %.2f realizado com sucesso!", valor)
      + getSaldo();
    } else {
      return "Valor de saque inválido ou saldo insuficiente!";
    }
  }

  public String transferir(double valor, Conta destino) {
    if (valor > 0.5 && valor <= this.saldo + taxaServico) {
      this.saldo -= valor + taxaServico;
      destino.depositar(valor);
      return String.format("Transferência de R$ %.2f realizada com sucesso para %s!", valor, destino.getTitular())
      + getSaldo();
    } else {
      return "Valor de transferência inválido ou saldo insuficiente!";
    }
  }

  public String pagar (double valor) {
    if (valor > 0.5 && valor <= this.saldo + taxaServico) {
      this.saldo -= valor + taxaServico;
      return String.format("Pagamento de R$ %.2f realizado com sucesso!", valor)
      + getSaldo();
    } else {
      return "Valor de pagamento inválido ou saldo insuficiente!";
    }
  }
}
