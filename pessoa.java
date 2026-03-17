package imc;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 1061288
 */

import java.util.Calendar;

public class pessoa {
    private String Classificacao;
    private String nome;
    private String SobreNome;
    private int idade;
    private double altura;
    private double peso;
    private double imc;
    private Data data_nascimento;

    public pessoa() {

    }

    public int calculaIdade(Data nascimento){
        Calendar hoje = Calendar.getInstance();

        int anoAtual = hoje.get(Calendar.YEAR);

        int idade = anoAtual - nascimento.getAno();
        setIdade(idade);

        return idade;

    }

    public pessoa(String nome, String sobrenome, double altura, double peso, Data dataNascimento) {
        this.nome = nome;
        this.SobreNome = sobrenome;
        this.altura = altura;
        this.peso = peso;
        this.data_nascimento = dataNascimento;
    }


    public double calculaImc(){
        double peso = getPeso();
        double alturaa = getAltura();
        double resultado = (peso / (alturaa * alturaa));
        setImc(resultado);
        return resultado;

    }

    public String  InformaObesidade(){
        double obesidade = calculaImc();
        if (obesidade < 18.5){
            return "Abaixo do peso";
        }else if (obesidade >= 18.5 && obesidade <= 24.9){
            return "peso normal";
        }else if (obesidade >= 25 && obesidade <= 29.9){
            return "sobrepeso";
        }else if (obesidade >= 30 && obesidade <=34.9){
            return "obesidade grau 1";
        }else if (obesidade >= 35 && obesidade <=39.9){
            return "obesidade grau 2";
        }else{
            return "obesidade grau 3";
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
