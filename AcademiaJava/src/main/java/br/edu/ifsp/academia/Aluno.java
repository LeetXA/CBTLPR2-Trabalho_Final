package br.edu.ifsp.academia;

public class Aluno {
    private final String nome;
    private final int idade;
    private final float peso;
    private final float altura;
    private final String objetivo;

    public Aluno(String nome, int idade, float peso, float altura, String objetivo) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;
    }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public float getPeso() { return peso; }
    public float getAltura() { return altura; }
    public String getObjetivo() { return objetivo; }
}