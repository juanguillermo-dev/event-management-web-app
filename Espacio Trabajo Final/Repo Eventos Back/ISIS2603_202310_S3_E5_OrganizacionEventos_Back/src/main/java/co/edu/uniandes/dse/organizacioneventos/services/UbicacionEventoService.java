package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UbicacionRepository;
import lombok.extern.slf4j.Slf4j;
import java.util.List;

import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;


@Slf4j
@Service
public class UbicacionEventoService {
    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private UbicacionRepository ubicacionRepository;

    @Transactional
    public EventoEntity addEvento(Long eventoId, Long ubicacionId) throws EntityNotFoundException {
        log.info("Inicia proceso de agregarle un evento a la ubicacion con id = {0}", ubicacionId);
        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("Ubicacion not found");
        Optional <EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
        if (eventoEntity.isEmpty())
            throw new EntityNotFoundException("Evento not found");
        ubicacionEntity.get().getEvento().add(eventoEntity.get());
        log.info("Termina proceso de agregarle un evento a la ubicacion con id = {0}", ubicacionId);
        return eventoEntity.get();   
    }

    @Transactional
    public List<EventoEntity> getEventos(Long ubicacionId) throws EntityNotFoundException {
        log.info("Inicia proceso de consultar todos los eventos de la ubicacion con id = {0}", ubicacionId);
        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("Ubicacion not found");
        log.info("Finaliza proceso de consultar todos los eventos de la ubicacion con id = {0}", ubicacionId);
        return ubicacionEntity.get().getEvento();
    }


    @Transactional
    public EventoEntity getEvento(Long ubicacionId, Long eventoId) throws EntityNotFoundException, IllegalOperationException {
        log.info("Inicia proceso de consultar un evento de la ubicacion con id = {0}", ubicacionId);
        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("Ubicacion not found");
        Optional <EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
        if (eventoEntity.isEmpty())
            throw new EntityNotFoundException("Evento not found");
        log.info("Finaliza proceso de consultar un evento de la ubicacion con id = {0}", ubicacionId);
        if (ubicacionEntity.get().getEvento().contains(eventoEntity.get()))
            return eventoEntity.get();
        else
            throw new IllegalOperationException("Evento not found in ubicacion");
    }

    @Transactional
    public List<EventoEntity> replaceEventos(Long ubicacionId, List<EventoEntity> eventos) throws EntityNotFoundException {
        log.info("Inicia proceso de actualizar la ubicacion con id = {0}", ubicacionId);
        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("Ubicacion not found");
        ubicacionEntity.get().setEvento(eventos);
        log.info("Termina proceso de reemplazar los eventos de la ubicacion con id = {0}", ubicacionId);
        return ubicacionEntity.get().getEvento();
    }

}