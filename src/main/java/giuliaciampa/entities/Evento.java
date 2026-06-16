package giuliaciampa.entities;

import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
@Table(name = "eventi")

public class Evento {
    //ATTRIBUTI
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_eventi", unique = true, nullable = false)
    private long id;

    @Column(nullable = false, unique = true)
    private String titolo;

    @Column(nullable = false)
    private LocalDate data_evento;

    @Column(nullable = true)
    private String descrizione;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_di_evento")
    private TipoEvento tipo_evento;

    @Column(name = "numero_massimo_partecipanti", nullable = false)
    private int numero_massimo_partecipanti;

    //COSTRUTTORE
    public Evento(String titolo, LocalDate data_evento, String descrizione, TipoEvento tipo_evento, int numero_massimo_partecipanti) {
        this.titolo = titolo;
        this.data_evento = data_evento;
        this.descrizione = descrizione;
        this.tipo_evento = tipo_evento;
        this.numero_massimo_partecipanti = numero_massimo_partecipanti;
    }

    //COSTRUTTORE VUOTO
    public Evento() {
    }

    //GETTER E SETTER
    public long getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public LocalDate getDataEvento() {
        return data_evento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public TipoEvento getTipoEvento() {
        return tipo_evento;
    }

    public int getNumeroMassimoPartecipanti() {
        return numero_massimo_partecipanti;
    }

    @Override
    public String toString() {
        return "Evento{" +
                "id=" + getId() +
                ", titolo='" + getTitolo() + '\'' +
                ", data_evento=" + data_evento +
                ", descrizione='" + getDescrizione() + '\'' +
                ", tipo_evento=" + tipo_evento +
                ", numero_massimo_partecipanti=" + numero_massimo_partecipanti +
                ", dataEvento=" + getDataEvento() +
                ", tipoEvento=" + getTipoEvento() +
                ", numeroMassimoPartecipanti=" + getNumeroMassimoPartecipanti() +
                '}';
    }
}