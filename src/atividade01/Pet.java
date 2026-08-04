package atividade01;

public class Pet {

    public String nome;
    public int idade;
    public String raca;
    public double peso;
    public double energia;

    public Pet() {
    }

    public Pet(String nome, int idade, String raca, double peso, double energia) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
        this.peso = peso;
        this.energia = energia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getEnergia() {
        return energia;
    }

    public void setEnergia(double energia) {
        this.energia = energia;
    }

    @Override
    public String toString() {
        return "Pet{" + "nome=" + nome + ", idade=" + idade + ", raca=" + raca + ", peso=" + peso + ", energia=" + energia + '}';
    }

}
