package co.edu.uniandes.dse.organizacioneventos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;

@Repository
public interface ServicioRepositorio extends JpaRepository<ServicioEntity, Long> {}