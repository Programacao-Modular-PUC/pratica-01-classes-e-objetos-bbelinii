/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package imc;
import java.util.Scanner;

/**
 *
 * @author 1061288
 */
public class IMC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        pessoa[] vetorPessoas = new pessoa[10];

        for (int i = 0; i < vetorPessoas.length; i++) {

            System.out.println("Digite o nome:");
            String nome = entrada.nextLine();

            System.out.println("Digite o sobrenome:");
            String sobrenome = entrada.nextLine();

            // compara com a pessoa anterior
            if (i > 0 &&
                    nome.equalsIgnoreCase(vetorPessoas[i - 1].getNome()) &&
                    sobrenome.equalsIgnoreCase(vetorPessoas[i - 1].getSobreNome())) {

                System.out.println("Cadastro encerrado.");
                break;
            }

            System.out.println("Digite o dia:");
            int dia = entrada.nextInt();

            System.out.println("Digite o mes:");
            int mes = entrada.nextInt();

            System.out.println("Digite o ano:");
            int ano = entrada.nextInt();

            System.out.println("Digite a altura:");
            double altura = entrada.nextDouble();

            System.out.println("Digite o peso:");
            double peso = entrada.nextDouble();

            entrada.nextLine(); // limpa o ENTER do teclado

            Data nascimento = new Data(dia, mes, ano);
            vetorPessoas[i] = new pessoa(nome, sobrenome, altura, peso, nascimento);

            int idade = vetorPessoas[i].calculaIdade(nascimento);
            vetorPessoas[i].setIdade(idade);


        }

        entrada.close();
        imprimeDados(vetorPessoas);
    }

    public static void imprimeDados(pessoa vetorPessoas[]){

        for(int i = 0; i < vetorPessoas.length; i++){
            if (vetorPessoas[i] != null){
                System.out.println("Cadastro " + (i + 1) + ":");
                System.out.println("Nome completo: " + vetorPessoas[i].getNome() + " " + vetorPessoas[i].getSobreNome());
                System.out.println("Nome de Referencia: " + vetorPessoas[i].getSobreNome() + ", " + vetorPessoas[i].getNome());
                System.out.println("Idade: " + vetorPessoas[i].getIdade());
                System.out.println("Peso: " + vetorPessoas[i].getPeso());
                System.out.println("Altura: " + vetorPessoas[i].getAltura());
                System.out.println("IMC: " + vetorPessoas[i].getImc());
                System.out.println("Classificacao: " + vetorPessoas[i].InformaObesidade());
                System.out.println();

            }



        }

    }

}