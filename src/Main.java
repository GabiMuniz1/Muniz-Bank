import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String nome = "Marília Muniz";
        String tipoConta = "Corrente";
        double saldo = 2500.00;
        int opcaoUsuario = 0;
        double subtrairValor = 0;


        System.out.print("**************************************\n");
        System.out.println("Dados iniciais do cliente:");
        System.out.println(" ");
        System.out.println("Nome:                    " + nome);
        System.out.println("Tipo conta:              " + tipoConta);
        System.out.println(String.format("Saldo inicial:           R$ %.2f", saldo));
        System.out.println("**************************************\n");

        String menu = """
                Escolha as seguintes opções:
                
                1- Consultar saldos
                2- Transferir valor 
                3- Receber valor
                4- Sair
                
                """;

        while (opcaoUsuario != 4) {
            System.out.println(menu);

            Scanner leitura = new Scanner(System.in);

            System.out.println("Digite a opção desejada: ");
            opcaoUsuario = leitura.nextInt();

            if (opcaoUsuario == 1) {
                System.out.println(String.format("O saldo atual é: R$%.2f", saldo));
            } else if (opcaoUsuario == 2) {
                System.out.println("Informe o valor que deseja transferir: ");
                subtrairValor = leitura.nextDouble();

                if (subtrairValor > saldo){
                    System.out.println("Não há saldo suficiente para realizar a transferência.");
                } else {
                    saldo -= subtrairValor;
                    System.out.println("Valor transferido com sucesso. Novo saldo: R$" + saldo);
                }
            }

            if (opcaoUsuario == 3) {
                System.out.println("Informe o valor a receber: ");
                double adicionarValor = leitura.nextDouble();

                saldo += adicionarValor;

                System.out.println(String.format("O saldo foi atualizado R$ %.2f", saldo));
            }

            if (opcaoUsuario > 4) {
                System.out.println("Opção invalida");
            }

            leitura.close();
        }
    }
}