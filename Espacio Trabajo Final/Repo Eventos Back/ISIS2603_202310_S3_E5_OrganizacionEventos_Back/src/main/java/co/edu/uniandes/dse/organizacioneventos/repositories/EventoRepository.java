package co.edu.uniandes.dse.organizacioneventos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;

@Repository
public interface EventoRepository extends JpaRepository<EventoEntity, Long> { }