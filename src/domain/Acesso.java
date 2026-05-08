package domain;

import java.time.LocalDate;
import java.time.LocalTime;

public class Acesso {
    private static Long contadorId = 0L;
    private Long id;
    private Usuario usuario;
    private LocalDate data;
    private LocalTime entrada;
    private LocalTime saida;

    public Acesso(Usuario usuario, LocalDate data, LocalTime entrada) {
        this.usuario = usuario;
        this.data = data;
        this.entrada = entrada;
        this.id = ++contadorId;
    }

    @Override
    public String toString() {
        return "Acesso{" +
                "id=" + id +
                ", usuario=" + usuario +
                ", data=" + data +
                ", entrada=" + entrada +
                ", saida=" + saida +
                '}';
    }

    public static Long getContadorId() {
        return contadorId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getEntrada() {
        return entrada;
    }

    public void setEntrada(LocalTime entrada) {
        this.entrada = entrada;
    }

    public LocalTime getSaida() {
        return saida;
    }

    public void setSaida(LocalTime saida) {
        this.saida = saida;
    }
}
