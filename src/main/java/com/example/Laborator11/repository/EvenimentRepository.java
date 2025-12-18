package com.example.Laborator11.repository;

import com.example.Laborator11.entity.Eveniment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EvenimentRepository extends JpaRepository <Eveniment,Long> {
    List<Eveniment> findByLocatie(String locatie);
    List<Eveniment> findByDataEveniment(LocalDate dataEveniment);
}
