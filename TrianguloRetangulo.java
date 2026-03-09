/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projeto2;
import java.util.Scanner;

/**
 *
 * @author 1061288
 */
public class TrianguloRetangulo {
    
    public int c1;
    public int c2;
    public int h;
    
    public static void main(String[] args) {
        TrianguloRetangulo t1 = new TrianguloRetangulo();
        Scanner entrada = new Scanner(System.in);
        int a, b, c;
        
        a = entrada.nextInt();
        b = entrada.nextInt();
        c = entrada.nextInt();
        
        t1.c1 = a;
        t1.c2 = b;
        int area = t1.CalculaArea(a, b);
        int hipotenusa = t1.CalculaHipotenusa(a, b);
        System.out.println("area = "+area);
        System.out.println("hipotenusa = "+hipotenusa);
 
        
    }
    public int CalculaArea(int a, int b){
        int resultado;
        resultado = (a * b) / 2;
        return resultado;
        
    }
    
    public int CalculaHipotenusa(int cateto1, int cateto2){
    int hipo;
    
    hipo = (int) Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));
    
    return hipo;
}
}

