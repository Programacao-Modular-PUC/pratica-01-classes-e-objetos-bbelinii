/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package imc;

/**
 *
 * @author 1061288
 */
public class pessoa {
    private String nome;
    private String SobreNome;
    private int idade;
    private double altura;
    private double peso;
    private double imc;
    
    public pessoa(String nome, String SobreNome, int idade, double altura, double peso) {
        this.nome = nome;
        this.SobreNome = SobreNome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }
    
    public double calculaImc(){
        double peso = getPeso();
        double alturaa = getAltura();
        double resultado = (peso / (alturaa * alturaa));
        return resultado;
        
    }
    
    public void InformaObesidade(){
        double obesidade = calculaImc();
        if (obesidade < 18.5){
        System.out.println("Abaixo do peso");
    }else if (obesidade >= 18.5 && obesidade <= 24.9){
        System.out.println("peso normal");
    }else if (obesidade >= 25 && obesidade <= 29.9){
        System.out.println("sobrepeso");
    }else if (obesidade >= 30 && obesidade <=34.9){
        System.out.println("obesidade grau 1");
    }else if (obesidade >= 35 && obesidade <=39.9){
        System.out.println("obesidade grau 2");
    }else if (obesidade >= 40){
        System.out.println("obesidade grau 3");
    }
    }

    

    public String getNome() {
        return nome;
    }

    /**
     * @return the SobreNome
     */
    public String getSobreNome() {
        return SobreNome;
    }

    /**
     * @param SobreNome the SobreNome to set
     */
    public void setSobreNome(String SobreNome) {
        this.SobreNome = SobreNome;
    }

    /**
     * @return the idade
     */
    public int getIdade() {
        return idade;
    }

    /**
     * @param idade the idade to set
     */
    public void setIdade(int idade) {
        this.idade = idade;
    }

    /**
     * @return the altura
     */
    public double getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }

    /**
     * @return the peso
     */
    public double getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * @return the imc
     */
    public double getImc() {
        return imc;
    }

    /**
     * @param imc the imc to set
     */
    public void setImc(double imc) {
        this.imc = imc;
    }
     
}
