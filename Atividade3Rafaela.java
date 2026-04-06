import java.util.Random;
import java.util.Scanner;

public class Atividade3Rafaela {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcao;

        do {
        System.out.println("----- Menu -----");
        System.out.println("Digite o número da opção:");
        System.out.println("1. Atividade 1");
        System.out.println("2. Atividade 2");
        System.out.println("3. Atividade 3");
        System.out.println("4. Atividade 4");
        System.out.println("5. Atividade 5");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
        opcao = entrada.nextInt();

            if(opcao == 1) {
            atividade1(entrada);
         } else if (opcao == 2) {
            atividade2(entrada);
         } else if (opcao == 3) {
            atividade3(entrada);
         } else if (opcao == 4) {
            atividade4(entrada);
         } else if (opcao == 5) {
            atividade5(entrada);

         } else if (opcao == 0) {
                    System.out.println("Encerrando o programa");
            } else {
                
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

            while (opcao != 0);


        }

        public static void atividade1(Scanner entrada) {
        System.out.println("Executando Exercício 01...");
          
        for (int i = 5; i <= 500; i += 5) {
        System.out.println(i);
    }
        
    }

    public static void atividade2(Scanner entrada) {
        System.out.println("Executando Exercício 02...");
        
        Scanner sc = new Scanner(System.in);

    System.out.print("Digite o número da conta: ");
    int numeroConta = sc.nextInt();

    System.out.print("Digite o saldo inicial: ");
    double saldoInicial = sc.nextDouble();

    System.out.print("Digite o total de despesas: ");
    double totalDespesas = sc.nextDouble();

    System.out.print("Digite o total de créditos aplicados: ");
    double totalCreditos = sc.nextDouble();

    System.out.print("Digite o limite de crédito autorizado: ");
    double limiteCredito = sc.nextDouble();

    
    double novoSaldo = saldoInicial + totalDespesas - totalCreditos;

    
    System.out.println(" Resumo da Conta " + numeroConta );
    System.out.printf("Novo saldo: R$ %.2f\n", novoSaldo);

    
    if (novoSaldo > limiteCredito) {
        System.out.println("Limite de crédito excedido.");
    } else {
        System.out.println("Limite de crédito dentro do permitido.");
    }

    }

    public static void atividade3(Scanner entrada) {
        System.out.println("Executando Exercício 03...");
        
        Scanner sc = new Scanner(System.in);

    int senhaCorreta = 1234; 
    int tentativasMaximas = 3;
    boolean acessoGarantido = false;

    for (int i = 1; i <= tentativasMaximas; i++) {
        System.out.print("Digite a senha numérica: ");
        int senhaDigitada = entrada.nextInt();

        if (senhaDigitada == senhaCorreta) {
            System.out.println("Acesso permitido");
            acessoGarantido = true;
            break; 
        } else {
            if (i < tentativasMaximas) {
                System.out.println("Senha incorreta");
            }
        }
    }
}


    public static void atividade4(Scanner entrada) {
        System.out.println("Executando Exercício 04...");
        Scanner sc = new Scanner(System.in);
    Random random = new Random();
    boolean jogarNovamente;

    do {
        int numeroSecreto = random.nextInt(100) + 1; 
        int tentativasRestantes = 10;
        int tentativaAtual = 0;
        boolean acertou = false;

        System.out.println("----- NOVO JOGO -----");
        System.out.println("Tente adivinhar o número secreto entre 1 e 100.");
        System.out.println("Você tem 10 tentativas.");

        while (tentativasRestantes > 0) {
            System.out.println("Tentativas restantes: " + tentativasRestantes);
            System.out.print("Digite seu palpite: ");
            
            
            if (!sc.hasNextInt()) {
                System.out.println("Por favor, digite um número válido.");
                sc.next(); 
                continue;
            }
            
            int palpite = sc.nextInt();
            tentativaAtual++;
            tentativasRestantes--;

            if (palpite == numeroSecreto) {
                acertou = true;
                break;
            } else if (palpite < numeroSecreto) {
                System.out.println("Muito baixo!");
            } else {
                System.out.println("Muito alto!");
            }
        }

        // Resultado final
        if (acertou) {
            System.out.println("Acertou! Você venceu em " + tentativaAtual + " tentativas.");
        } else {
            System.out.println("Você perdeu! As tentativas acabaram.");
            System.out.println("O número secreto era: " + numeroSecreto);
        }

        
        System.out.print("Deseja jogar novamente? (s/n): ");
        String resposta = sc.next();
        jogarNovamente = resposta.equalsIgnoreCase("s");

    } while (jogarNovamente);

    System.out.println("Obrigado por jogar!");
}
    

    public static void atividade5(Scanner entrada) {
        System.out.println("Executando Exercício 05...");
        
        Scanner sc = new Scanner(System.in);

    System.out.print("Digite o valor que deseja sacar (R$): ");
    int valorSaque = sc.nextInt();

    
    if (valorSaque <= 0) {
        System.out.println("Valor de saque inválido. Por favor, tente novamente com um valor positivo.");
    } else {
        System.out.println("Processando saque de R$ " + valorSaque + "...");
        calcularNotas(valorSaque);
    }

}

        public static void calcularNotas(int valor) {
             int[] notasDisponiveis = {100, 50, 20, 10, 5, 2, 1};
             int valorRestante = valor;

                System.out.println("Notas entregues:");

                 for (int nota : notasDisponiveis) {
                     int quantidadeNotas = valorRestante / nota;
        
                        if (quantidadeNotas > 0) {
                         System.out.println(quantidadeNotas + " nota(s) de R$ " + nota);
                        valorRestante %= nota; 
             }
         }
     }
    
}
        
