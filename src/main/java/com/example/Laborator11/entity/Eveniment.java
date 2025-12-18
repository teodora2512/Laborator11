package com.example.Laborator11.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "evenimente")

public class Eveniment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String denumire;
    private String locatie;

    @Column(name = "data_eveniment")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataEveniment;

    @Column(name = "timp_eveniment")
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime timpEveniment;

    private Float pret;

    public Eveniment() {}

    public Eveniment(String denumire, String locatie, LocalDate dataEveniment, LocalTime timpEveniment, Float pret) {
        this.denumire = denumire;
        this.locatie = locatie;
        this.dataEveniment = dataEveniment;
        this.timpEveniment = timpEveniment;
        this.pret = pret;
    }

    // getters + setters (generate via IDE)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDenumire() { return denumire; }
    public void setDenumire(String denumire) { this.denumire = denumire; }

    public String getLocatie() { return locatie; }
    public void setLocatie(String locatie) { this.locatie = locatie; }

    public LocalDate getDataEveniment() { return dataEveniment; }
    public void setDataEveniment(LocalDate dataEveniment) { this.dataEveniment = dataEveniment; }

    public LocalTime getTimpEveniment() { return timpEveniment; }
    public void setTimpEveniment(LocalTime timpEveniment) { this.timpEveniment = timpEveniment; }

    public Float getPret() { return pret; }
    public void setPret(Float pret) { this.pret = pret; }
}
