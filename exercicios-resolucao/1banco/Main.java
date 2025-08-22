
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int abrirConta = 0;
        int opcao = 0;

        do {
            System.out.println("Deseja abrir uma conta? ");
            System.out.println("Digite '1' para SIM e '2' para NÃO");
            abrirConta = scanner.nextInt();

            switch (abrirConta) {
                case 1:
                    System.out.println("Para abrir sua conta digite o seu depósito inicial: ");
                    double deposito = scanner.nextDouble();
                    ContaBancaria conta1 = new ContaBancaria(deposito);
                    System.out.println("Parabéns você abriu sua conta, seu saldo é de " + deposito);
                    System.out.println("=============================================================");
                     do { 
                        System.out.println("Escolha uma opção: ");
                        System.out.println("=============================================================");
                        System.out.println("(0) Sair");
                        System.out.println("(1) Consultar saldo");
                        System.out.println("(2) Consultar cheque especial");
                        System.out.println("(3) Depositar dinheiro");
                        System.out.println("(4) Sacar dinheiro");
                        System.out.println("(5) Pagar um boleto");
                        System.out.println("(6) Verificar se a conta está usando cheque especial");
                        opcao = scanner.nextInt();

                        switch (opcao) {
                            case 0:
                                System.out.println("Saindo do menu");
                                opcao = 0;
                                break;
                            case 1:
                                System.out.println("Saldo atual: " + conta1.consultarSaldo());
                                break;
                            case 2: 
                                System.out.println("Cheque especial disponivel: " + conta1.consultarChequeespecial());
                                break;
                            case 3: 
                                System.out.println("Digite o valor do depósito: ");
                                deposito = scanner.nextDouble();
                                conta1.depositar(deposito);
                                break;
                            case 4: 
                                System.out.println("Digite o valor do saque: ");
                                double saque = scanner.nextDouble();
                                if(conta1.sacar(saque)){
                                    System.out.println("Saque realizado!");
                                }else{
                                    System.out.println("Saldo insuficiente!");
                                }
                                break;
                            case 5:
                                System.out.println("Digite o valor do boleto: ");
                                double boleto = scanner.nextDouble();
                                if(conta1.pagarBoleto(boleto)){
                                    System.out.println("Pagamento do boleto realizado!");
                                }else{
                                    System.out.println("Saldo insuficiente!");
                                }
                                break;
                            case 6: 
                                if (conta1.usoChequeEspecial()) {
                                    System.out.println("Você está usando o cheque especial.");
                                } else {
                                    System.out.println("Você não está usando o cheque especial.");
                                }
                                break;
                            default:
                                System.out.println("Opção inválida! Tente novamente!");
                        }
                    } while (opcao <= 6 && opcao > 0);

                    break;
                default:
                    System.out.println("Até a próxima!");
                    System.out.println("Sistema encerrado");
            }
        }while (abrirConta != 2);
       
    }
}
