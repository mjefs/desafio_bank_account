import br.com.mjefs.bank_account.Account;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual o seu nome ?");
        String nome = sc.next();

        System.out.print("Valor a depositar: ");
        double valor = sc.nextDouble();

        Account account = new Account(nome, valor);

        System.out.println("Seu saldo é de  " + account.getSaldo() + " e seu cheque especial é de: " + account.getChequeEspecial());

        System.out.println("digite 1 para incira o sistema");
        int operacao = sc.nextInt();

        while (operacao != 0){

            System.out.println("Olá " + account.getNome() + " qual operação deseja realizar:");
            System.out.println("1- Consultar cheque especial");
            System.out.println("2- Depositar dinheiro;");
            System.out.println("3- Sacar dinheiro;");
            System.out.println("4- Pagar um boleto");
            System.out.println("0- Para encerrar o sistema");

            operacao = sc.nextInt();

            if (operacao == 1 ){
                System.out.println("No momento seu cheque especial é o valor de: " + account.getChequeEspecial());
            }
            else if (operacao == 2){
                System.out.println("Digite o valor do deposito: ");
                double value = sc.nextDouble();

                account.depositar(value);
                System.out.println("O seu saldo é de: " + account.getSaldo());
            } else if (operacao == 3) {
                System.out.println("Digite o valor que deseja sacar: ");
                double value = sc.nextDouble();

                account.saque(value);
                System.out.println("seu saldo agora é de: " + account.getSaldo());
            } else if (operacao == 4) {
                System.out.println("Digite o valor do boleto que deseja pagar: ");
                double value = sc.nextDouble();

                account.saque(value);
                System.out.println("Boleto no valor de " + value + " pago com sucesso, seu saldo agora é de: " + account.getSaldo());
            }
        }

        System.out.println("Sistema encerrado com sucesso");


        sc.close();
    }
}