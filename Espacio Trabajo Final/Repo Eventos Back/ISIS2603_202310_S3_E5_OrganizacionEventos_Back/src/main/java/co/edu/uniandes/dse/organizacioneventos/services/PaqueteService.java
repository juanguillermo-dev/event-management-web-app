package co.edu.uniandes.dse.organizacioneventos.services;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.repositories.PaqueteRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.ServicioRepositorio;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;

import java.util.Optional;

import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;


@Slf4j
@Service
public class PaqueteService {

    @Autowired
    PaqueteRepository paqueteRepository;

    @Autowired
    ServicioRepositorio servicioRepository;

    @Autowired 
    EventoRepository eventoRepository;


    @Transactional
    public PaqueteEntity createPaquete(PaqueteEntity paqueteEntity)throws IllegalOperationException {
        log.info("Inicia creacion paquete");
        if (paqueteEntity.getServicios() == null)
            throw new IllegalOperationException("El servicio es null");
            
        if (paqueteEntity.getEventos() == null)
            throw new IllegalOperationException("El paquete es null");

        log.info("Termina creacion proveedor");

        return paqueteRepository.save(paqueteEntity);
    }
    
    @Transactional
    public PaqueteEntity getPaquete(Long paqueteId) throws EntityNotFoundException{
        log.info("Inicia proceso de consultar el paquete con id = {0}", paqueteId);

        Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);

        if (paqueteEntity.isEmpty())
            throw new EntityNotFoundException("Paquete_Not_Found");

        log.info("Termina proceso de consultar el paquete con id = {0}", paqueteId);
        return paqueteEntity.get();
       
    }
    
    @Transactional
    public PaqueteEntity updatePaquete(Long paqueteId,PaqueteEntity paquete) throws EntityNotFoundException{
        log.info("Inicia proceso de actualizar el paquete con id = {0}", paqueteId);
        Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
        if (paqueteEntity.isEmpty())
            throw new EntityNotFoundException("Paquete_Not_Found");

        log.info("Termina proceso de actualizar el paquete con id = {0}", paqueteId);
        paquete.setId(paqueteId);

        log.info("Termina actualizacion del paquete {0}", paqueteId);
        return paqueteRepository.save(paquete);
       
    }
    @Transactional
    public void deletePaquete(Long paqueteId) throws EntityNotFoundException, IllegalOperationException {
        log.info("Inicia proceso de borrar el paquete con id = {0}", paqueteId);
        Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
        if (paqueteEntity.isEmpty())
        throw new EntityNotFoundException("Paquete_Not_Found");
        paqueteRepository.deleteById(paqueteId);
        log.info("Termina eliminacion del paquete {0}", paqueteId);
    }

    @Transactional
    public List<PaqueteEntity> getPaquetes() {
        log.info("Inicia consulta de todos los paquetes");
        return paqueteRepository.findAll();
    }
}