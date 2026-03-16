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
        System.out.println("Digite o nome:");
        String nome = entrada.nextLine();

        System.out.println("Digite o sobrenome:");
        String sobrenome = entrada.nextLine();

        System.out.println("Digite a idade:");
        int idade = entrada.nextInt();

        System.out.println("Digite a altura:");
        double altura = entrada.nextDouble();

        System.out.println("Digite o peso:");
        double peso = entrada.nextDouble();
        
        pessoa p1 = new pessoa(nome, sobrenome, idade, altura, peso);
        p1.calculaImc();
        p1.InformaObesidade();
    }   
    
    
}
