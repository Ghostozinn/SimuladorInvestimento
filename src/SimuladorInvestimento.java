import java.util.ArrayList;
import java.util.Scanner;                                                         //scanner importado a classe

     class SimuladorInvestiment {

        public static void main(String[] args){
            ArrayList<Simulação> historico = new ArrayList<>();              // nova arraylist     historico

        Scanner scanner = new Scanner(System.in);                             //scanner importado ao main

        double TAXA_POUPANCA = 0.005;
        double TAXA_RENDA_FIXA = 0.01;


        int menu = -1;

        while (menu != 0 ) {
            System.out.println("\n--- SISTEMA DE INVESTIMENTOS ---");

            System.out.println("1 - Realizar Nova Simulação");

            System.out.println("2 - Ver Histórico Completo");

            System.out.println("0 - Sair");

            menu = scanner.nextInt();
            scanner.nextLine();

            if (menu == 1){
                System.out.println("bem vindo");

                System.out.println(" ");

                System.out.println("informar nome");

                String nome = scanner.nextLine();                                                 //scanner

                System.out.println(" ");

                System.out.println("Digite o valor a ser investido");

                int valor = scanner.nextInt();                                                    //scanner

                System.out.println("quantos meses pretende deixar rendendo?");

                System.out.println(" ");

                int TempodeInvestimento = scanner.nextInt();

                System.out.println("gostaria de confirmar a operação de " + valor + " por " + TempodeInvestimento + " meses? " + "senhor " + nome);

                System.out.println(" ");
                System.out.println("1 - sim ");
                System.out.println("2 - não ");
                int resposta = scanner.nextInt();
                scanner.nextLine();
                if (resposta == 1) {

                    System.out.println("selecione o investimento senhor " + nome);

                    System.out.println("1 - poupança");
                    System.out.println(" ");
                    System.out.println("2- renda fixa");
                    System.out.println(" ");

                    int tipoInvestimento = scanner.nextInt();

                    if (tipoInvestimento == 1) {

                        double resultadoCalculado = jurospoupanca(valor, TAXA_POUPANCA, TempodeInvestimento);

                        Simulação s = new Simulação();

                        s.nome = nome;
                        s.resultado = resultadoCalculado;
                        s.tipo = "poupança";

                        historico.add(s);

                    } else if (tipoInvestimento == 2) {
                        double resultadoCalculado = jurosrendafixa(valor, TAXA_RENDA_FIXA, TempodeInvestimento);

                        Simulação s = new Simulação();

                        s.nome = nome;
                        s.resultado = resultadoCalculado;
                        s.tipo = "renda fixa";

                        historico.add(s);

                    }


                } else if (resposta == 2) {

                    System.out.println("a resposta foi nao");

                } else {

                    System.out.println("opcao invalida");

                }


            } else if (menu == 2) {
                System.out.println("\n--- HISTÓRICO DE SIMULAÇÕES ---");
                for (Simulação sim : historico) {
                    System.out.println("O cliente " + sim.nome + " simulou " + sim.tipo + " e o resultado foi: " + sim.resultado);
                }
            } else if (menu == 3) {
                break;
            }

        }




    }


         public static double jurospoupanca(int valor,double TAXA_POUPANCA,int TempodeInvestimento ) {                                                          //métodos

             double valorFinal = valor * (1 + TAXA_POUPANCA * TempodeInvestimento);

             System.out.println("o valor total de rendimento sera de  " + valorFinal);

            return valorFinal;
         }

         public static double jurosrendafixa(int valor, double TAXA_RENDA_FIXA, int TempodeInvestimento){

             double valorFinal = valor * (1 + TAXA_RENDA_FIXA * TempodeInvestimento);

             System.out.println("o valor total de rendimento sera de  " + valorFinal);

             return valorFinal;

         }
}
