import java.util.Scanner;

class EstruturasCondicionais {
    public static void main(String[] args) {
    /*
     * 1) Escreva um método que pergunte a idade ao(à) usuário(a) e imprima na tela
     * se ele(a) possui
     * maioridade (idade a partir de 18 anos) ou não.
     */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual a sua idade? ");
        int idade = scanner.nextInt();

        if (idade >= 18) {
            System.out.println("Você é maior de idade");
        } else {
            System.out.println("Você é menor de idade");
        }

        /*
         * 2) Utilizando a estrutura de decisão "if-else", implemente um método que
         * receba um número inteiro
         * como parâmetro e escreva por extenso o dia correspondente a este número.
         */

        System.out.println("Adicione um número de 1 a 7: ");
        int DiaDaSemana = scanner.nextInt();

        if (DiaDaSemana == 1) {
            System.out.println("Domingo");
        } 
        else if (DiaDaSemana == 2) {
            System.out.println("Segunda-feira");
        } 
        else if (DiaDaSemana == 3) {
            System.out.println("Terça-feira");
        } 
        else if (DiaDaSemana == 4) {
            System.out.println("Quarta-feira");
        } 
        else if (DiaDaSemana == 5) {
            System.out.println("Quinta-feira");
        } 
        else if (DiaDaSemana == 6) {
            System.out.println("Sexta-feira");
        } 
        else if (DiaDaSemana == 7) {
            System.out.println("Sábado");
        } 
        else {
            System.out.println("Adicione um número válido.");
        }

        // 3) Reescreva o método da questão anterior, adotando a estrutura "switch".
        System.out.println("Adicione um número de 1 a 7: ");
        int DiaDaSemana1 = scanner.nextInt();

        switch (DiaDaSemana1) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                System.out.println("Insira um número válido");
                break;
        }

        /*
         * 4) Escreva um método que solicite ao(à) professor(a) de uma disciplina que
         * informe a nota obtida por
         * um(a) estudante em cada uma das 3 unidades. Em seguida, o método deve
         * calcular a média final
         * obtida pelo(a) estudante na disciplina e, caso a média calculada seja igual
         * ou superior a 6.0, deve
         * informar que o(a) estudante está aprovado(a). Caso contrário, deve informar
         * que o(a) estudante
         * está reprovado(a).
         */
        System.out.println("Insira a nota do(a) estudante da primeira unidade: ");
        float nota1 = scanner.nextFloat();
        System.out.println("Insira a nota do(a) estudante da segunda unidade: ");
        float nota2 = scanner.nextFloat();
        System.out.println("Insira a nota do(a) estudante da terceira unidade: ");
        float nota3 = scanner.nextFloat();
        int notaFinal = (int) (nota1 + nota2 + nota3) / 3;

        if (notaFinal >= 6.0) {
            System.out.println("O(a) estudante está aprovado(a)");
        } 
        else {
            System.out.println("O(a) aluno está reprovado(a).");
        }

        /*
         * 5) Crie um método que solicite ao(à) usuário(a) que informe três números
         * inteiros. Caso algum
         * número seja repetido, o método deve imprimir uma mensagem de erro. Caso
         * contrário, o método
         * deverá imprimir os três números em ordem decrescente.
         */
        System.out.println("Insira um número inteiro: ");
        int num1 = scanner.nextInt();
        System.out.println("Insira um segundo número inteiro: ");
        int num2 = scanner.nextInt();
        System.out.println("Insira um terceiro número inteiro: ");
        int num3 = scanner.nextInt();
       

        if (num1 == num2 || num1 == num3 || num2 == num3) {
            System.out.println("Erro!!");
        } 
        else {
            if (num1 > num2 && num1 > num3 && num2 > num3) {
                int maior = num1;
                int meio = num2;
                int menor = num3;
                System.out.println("Os números em ordem decrescente: " + maior + "; " + meio + "; " + menor);
            } 
            else if (num1 > num2 && num1 > num3 && num2 < num3) {
                int maior = num1;
                int meio = num3;
                int menor = num2;
                System.out.println("Os números em ordem decrescente: " + maior + "; " + meio + "; " + menor);
            } 
            else if (num2 > num1 && num2 > num3 && num1 > num3) {
                int maior = num2;
                int meio = num1;
                int menor = num3;
                System.out.println("Os números em ordem decrescente: " + maior + "; " + meio + "; " + menor);
            } 
            else if (num2 > num1 && num2 > num3 && num1 < num3) {
                int maior = num2;
                int meio = num3;
                int menor = num1;
                System.out.println("Os números em ordem decrescente: " + maior + "; " + meio + "; " + menor);
            } 
            else if (num3 > num2 && num3 > num1 && num2 > num1) {
                int maior = num3;
                int meio = num2;
                int menor = num1;
                System.out.println("Os números em ordem decrescente: " + maior + "; " + meio + "; " + menor);
            } 
            else if (num3 > num2 && num3 > num1 && num2 < num1) {
                int maior = num3;
                int meio = num1;
                int menor = num2;
                System.out.println("Os números em ordem decrescente: " + maior + "; " + meio + "; " + menor);
            }
        }

        /*
         * 6) Crie um método que receba três números decimais como parâmetro. Caso os
         * dois primeiros
         * números sejam iguais, deverá somá-los (apenas os dois números). Caso
         * contrário, deverá
         * multiplicá-los. Ao final, utilizando o tipo booleano, o método deve retornar
         * se o resultado obtido é
         * maior que o terceiro número ou não.*/
        
        
         
         
        
          
          
        
    
         

        /*
         * 7) O Índice de Massa Corporal (IMC) é reconhecido como padrão internacional
         * para avaliar o grau de
         * sobrepeso e obesidade de pessoas adultas. Ele é obtido a partir da divisão do
         * peso de uma pessoa
         * (em kg) pela sua altura ao quadrado (em metros). Ou seja, [0,30]
         */

         System.out.println("Qual o seu peso? ");
            float peso = scanner.nextFloat();
            System.out.println("Qual a sua altura? ");
            float altura = scanner.nextFloat();
        float IMC = peso/(altura*altura);
        if ( IMC > 18.5 && IMC < 24.9){
             System.out.println("Você está em com o peso normal");
            
        }
        else if( IMC < 18.5){
             System.out.println("Você está abaixo do peso");
            
        }
        else if(IMC > 24.9 && IMC < 29.9){
             System.out.println("Você está com sobrepeso!");
            
        }
        
        else if(IMC > 30 && IMC < 35.9){
             System.out.println("Você está com obesidade grau I!");
        }
 else if(IMC > 35 && IMC > 39.9){
            System.out.println("Você está com obesidade grau II!");
        }
else if(IMC > 40){
            System.out.println("Você está com obesidade grau III!");
        }

        /*
         * 8) Escreva um método capaz de armazenar nome, sexo (caracteres 'F' ou 'M') e
         * idade de 3 pessoas
         * informadas pelo(a) usuário(a). Em seguida: [0,50]
         * a. altere o método de modo que seja informado quantas pessoas são do sexo
         * masculino e
         * quantas são do sexo feminino.
         * b. altere o método para informar o nome da pessoa mais jovem.
         * c. altere o método para verificar se existe alguma idade repetida. Caso
         * exista, essa idade deve
         * ser informada pelo programa.
         */
        System.out.println("informe o nome da primeira pessoa: ");
        String nome1 = scanner.nextLine();
        System.out.println("informe o sexo da pessoa 1(M/F): ");
        char sexo1 = scanner.nextLine().charAt(0);
        System.out.println("idade da pessoa 1: ");
        int idade1 = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("informe o nome da pessoa 2: ");
        String nome2 = scanner.nextLine();
        System.out.println("informe o sexo da pessoa 2(M/F): ");
        char sexo2 = scanner.nextLine().charAt(0);
        System.out.println("idade da pessoa 2: ");
        int idade2 = scanner.nextInt();
        scanner.nextLine();
        
        
        System.out.println("informe o nome da pessoa 3: ");
        String nome3 = scanner.nextLine();
        System.out.println("informe o sexo da pessoa 3(M/F): ");
        char sexo3 = scanner.nextLine().charAt(0);
        System.out.println("idade da pessoa 3: ");
        int idade3 = scanner.nextInt();
 
        if(sexo1 == 'M' && sexo2 == 'M' && sexo3 == 'M' ){
         System.out.println("Todos são do sexo Masculino");
         }
         
         else if (sexo1 == 'M' && sexo2 == 'F' && sexo3 == 'M' || sexo1 == 'F' && sexo2 == 'M' && sexo3 == 'M' || sexo1 == 'M'&& sexo2 == 'M' && sexo3 == 'F'){
         System.out.println("Dois são do sexo Masculino e uma do Feminino");
         }
         
         else if (sexo1 == 'F' && sexo2 == 'F' && sexo3 == 'M' || sexo1 == 'F' && sexo2 == 'M' && sexo3 == 'F'|| sexo1== 'M' && sexo2 == 'F' && sexo3 == 'F' ){
         System.out.println("Dois são do sexo Feminino e uma do Masculino");
         }
         
         else if (sexo1 == 'F' && sexo2 == 'F' && sexo3 == 'F'){
         System.out.println("Todos são do sexo Feminino");
         }
         
        if(idade1 < idade2 && idade2 < idade3 || idade1 < idade3 && idade3 < idade2){
            System.out.println("O mais jovem é: " + nome1);
        }
        else if(idade2 < idade3 && idade3 < idade1 || idade2 < idade1 && idade1 < idade3){
            System.out.println("O mais jovem é: " + nome2);
        }
        else if(idade3 < idade2 && idade2 < idade1 || idade3 < idade1 && idade1 < idade2){
           System.out.println("O mais jovem é: " + nome3); 
        }
            
        
        scanner.close();
        
    } 
 }
    

