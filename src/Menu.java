import java.util.Scanner;

public class Menu {

    // atributos
    double num1, num2, num3, resultado;
    String operacao;// --> não é uma variável primitiva, logo tem letra maiuscula pois pode ser manipulada
    boolean continuar =  true;

    // métodos

    public void calculadora(){ // --> void não tem retorno
        // Para usar a calculadora nós vamos utilizar uma biblioteca de scanner
        Scanner sc = new Scanner(System.in); // permite entrada de dados
        // Usar um laço de repetição --> do while

        do {
            System.out.println("===Calculadora simples===");
            System.out.println("===Escolha a operação:===");
            System.out.println("1. Soma                 |");
            System.out.println("2. Subtração            |");
            System.out.println("3. Multiplicação        |");
            System.out.println("4. Divisão              |");
            System.out.println("5. Potência             |");
            System.out.println("6. Raiz                 |");
            System.out.println("7. Soma de três números |");
            System.out.println("8. Sair                 |");
            System.out.println("=========================");
            // lê o que o usuário digitou
            operacao = sc.next();
            
            Calculos cl = new Calculos();
            //Escolhi a operação --> decisão
            switch (operacao) {
                case "1":
                    digiteNumeros();
                    resultado = cl.soma(num1, num2);
                    System.out.println("O resultado é "+resultado);
                    System.out.println("------------------------------");
                    break;
                case "2":
                    digiteNumeros();
                    resultado = cl.subtracao(num1, num2);
                    System.out.println("O resultado é "+resultado);
                    System.out.println("------------------------------");
                    break;
                case "3":
                    digiteNumeros();
                    resultado = cl.multi(num1, num2);
                    System.out.println("O resultado é "+resultado);
                    System.out.println("------------------------------");
                    break;
                case "4":
                    digiteNumeros();
                    // verificar se o Nº 2 não é zero
                    if (num2 == 0) {
                        System.out.println("O dividendo não pode ser igual a zero, digite novamente.");
                    } else {
                        resultado = cl.div(num1, num2);
                        System.out.println("O resultado é "+resultado);
                        System.out.println("------------------------------");
                    }
                    break;
                case "5":
                    digiteNumeros();
                    resultado = cl.potencia(num1, num2);
                    System.out.println("O resultado é "+resultado);
                    System.out.println("------------------------------");
                    break;
                case "6":
                    System.out.println("Informe o Nº1: ");
                    num1 = sc.nextDouble();
                    resultado = cl.raiz(num1);
                    System.out.println("O resultado é "+resultado);
                    System.out.println("------------------------------");
                    break;
                case "7":
                    digiteNumeros();
                    System.out.println("Informe o Nº3: ");
                    num3 = sc.nextDouble();
                    resultado = cl.soma(num1, num2);
                    resultado = (resultado+num3);
                    System.out.println("O resultado é "+resultado);
                    System.out.println("------------------------------");
                    break;
                case "8":
                    continuar = false;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Digite uma operação válida.");
                    break;
            }
        } while (continuar);
        sc.close();
    }

    public void digiteNumeros(){
        Scanner sc = new Scanner(System.in);
            System.out.println("Informe o Nº1: ");
            num1 = sc.nextDouble();
            System.out.println("Informe o Nº2: ");
            num2 = sc.nextDouble();
    }
}
