package domain;

import java.time.LocalDate;
import java.time.LocalTime;

public class ListagemUsuarios {
    private String nome;
    private int matricula;
    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;

    public ListagemUsuarios(String nome, int matricula, LocalTime entrada) {
        this.nome = nome;
        this.matricula = matricula;
        this.entrada = entrada;
    }

    public ListagemUsuarios(String nome, int matricula, LocalDate data, LocalTime entrada, LocalTime saida) {
        this.nome = nome;
        this.matricula = matricula;
        this.data = data;
        this.entrada = entrada;
        this.saida = saida;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getSaida() {
        return saida;
    }

    public void setSaida(LocalTime saida) {
        this.saida = saida;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public LocalTime getEntrada() {
        return entrada;
    }

    public void setEntrada(LocalTime entrada) {
        this.entrada = entrada;
    }
}
