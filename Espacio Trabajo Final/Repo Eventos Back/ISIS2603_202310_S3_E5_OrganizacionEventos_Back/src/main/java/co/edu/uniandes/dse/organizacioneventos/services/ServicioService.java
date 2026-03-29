package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.ProveedorRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.ServicioRepositorio;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ServicioService {

    @Autowired
    ServicioRepositorio servicioRepository;

    @Autowired
    ProveedorRepository proveedorRepository;
    

    @Transactional
    public ServicioEntity createServicio (ServicioEntity servicioEntity) throws IllegalOperationException {
    
        log.info("Inicia creacion servicio");

        
    
        List<ProveedorEntity> proveedores = servicioEntity.getProveedores();
		if (!proveedores.isEmpty()){

            for (int i = 0; i < proveedores.size(); i++){

                Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedores.get(i).getId());

                if (proveedorEntity.isEmpty())
                    throw new IllegalOperationException("El proveedor es empty");

            }
        }

        
        log.info("Termina creacion servicio");
        return servicioRepository.save(servicioEntity);
        }


    @Transactional
    public ServicioEntity getServicio(Long servicioId) throws EntityNotFoundException {
        log.info("Inicia proceso de consultar el servicio con id = {0}", servicioId);

        Optional < ServicioEntity > servicioEntity = servicioRepository.findById(servicioId);
        if (servicioEntity.isEmpty())
            throw new EntityNotFoundException("SERVICIO_Not_Found");

        log.info("Termina proceso de consultar el servicio con id = {0}", servicioId);
        
        return servicioEntity.get();
    }

        //U
    @Transactional
    public ServicioEntity updateServicio (Long servicioId,ServicioEntity servicio) throws EntityNotFoundException{

        log.info("Inicia proceso de actualizar el servicio con id = {0}", servicioId);
        Optional < ServicioEntity > servicioEntity = servicioRepository.findById(servicioId);
        if (servicioEntity.isEmpty())
            throw new EntityNotFoundException("Evento_Not_Found");

        log.info("Termina proceso de actualizar el servicio con id = {0}", servicioId);
        servicio.setId(servicioId); 

        log.info("Termina actualizacion del servicio {0}", servicioId);
        return servicioRepository.save(servicio);
    }

    @Transactional
    public void deleteServicio(Long servicioId) throws EntityNotFoundException {
        log.info("Inicia proceso de borrar el servicio con id = {0}", servicioId);
        Optional < ServicioEntity > servicioEntity = servicioRepository.findById(servicioId);
        if (servicioEntity.isEmpty())
            throw new EntityNotFoundException("SERVICIO_Not_Found");

        servicioRepository.deleteById(servicioId);
        log.info("Termina proceso de borrar el servicio con id = {0}", servicioId);
    }


    @Transactional
    public List<ServicioEntity> getServicios() {
        log.info("Inicia consulta de todos los servicios");
        return servicioRepository.findAll();
    }


} 
