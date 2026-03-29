package co.edu.uniandes.dse.organizacioneventos.services;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.repositories.ProveedorRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UbicacionRepository;

import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;

import java.util.Optional;

import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;


@Slf4j
@Service
public class UbicacionService {

    @Autowired
    ProveedorRepository proveedorRepository;

    @Autowired
    UbicacionRepository ubicacionRepository;

    @Autowired 
    EventoRepository eventoRepository;

    @Transactional
    public UbicacionEntity createUbicacion(UbicacionEntity ubicacionEntity)throws IllegalOperationException {
        log.info("Inicia creacion ubicacion");
        if (ubicacionEntity == null) {
			throw new IllegalOperationException("Ubicacion is null");
		}

        log.info("Termina creacion ubicacion");

        return ubicacionRepository.save(ubicacionEntity);
    }

    @Transactional
    public UbicacionEntity getUbicacion (Long ubicacionId) throws EntityNotFoundException {
        log.info("Inicia proceso de consultar la ubicacion con id = {0}", ubicacionId);

        Optional < UbicacionEntity > ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("Ubicacion_Not_Found");

        log.info("Termina proceso de consultar la ubicacion con id = {0}", ubicacionId);
        
        return ubicacionEntity.get();
    }

    @Transactional
    public List<UbicacionEntity> getUbicaciones() {
        log.info("Inicia consulta de todos las ubicaciones");
        return ubicacionRepository.findAll();
    }

    @Transactional
    public UbicacionEntity updateUbicacion( Long ubicacionId, UbicacionEntity ubicacion) throws EntityNotFoundException{
    
        log.info("Inicia proceso de actualizar la ubicacion con id = {0}", ubicacionId);
        Optional < UbicacionEntity > ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("Ubicacion_Not_Found");

        ubicacion.setId(ubicacionId);

        log.info("Termina actualizacion de la ubicaicon {0}", ubicacionId);
        return ubicacionRepository.save(ubicacion);
    }

    @Transactional
    public void deleteUbicacion(Long ubicacionId) throws EntityNotFoundException {
        log.info("Inicia proceso de borrar la ubicacion con id = {0}", ubicacionId);
        Optional < UbicacionEntity > ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("Ubicacion_Not_Found");

        ubicacionRepository.deleteById(ubicacionId);
        log.info("Termina proceso de borrar la ubicacion con id = {0}", ubicacionId);
    }    
}
    
    