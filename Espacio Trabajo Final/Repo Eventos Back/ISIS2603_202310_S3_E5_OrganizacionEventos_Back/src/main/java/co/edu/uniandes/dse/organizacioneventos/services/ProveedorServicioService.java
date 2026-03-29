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
public class ProveedorServicioService {
    @Autowired
	private ServicioRepositorio servicioRepository;

	@Autowired
	private ProveedorRepository proveedorRepository;
    // Asocia un servicio a un proveedor
    @Transactional
    public ServicioEntity addServicio(Long proveedorId, Long servicioId) throws EntityNotFoundException{
        log.info("Inicia proceso de asociarle un servicio al proveedor con id = {0}", proveedorId);
        Optional <ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
        if (servicioEntity.isEmpty())
            throw new EntityNotFoundException("SERVICIO_NOT_FOUND");
        Optional <ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if(proveedorEntity.isEmpty())
            throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");
        proveedorEntity.get().getServicios().add(servicioEntity.get());
        log.info("Termina proceso de asociarle un servicio al proveedor con id = {0}", proveedorId);
        return servicioEntity.get();

    }
    @Transactional
    public List<ServicioEntity> getServicios(Long proveedorId) throws EntityNotFoundException{
        log.info("Inicia proceso de consultar todos los servicios del proveedor con id = {0}", proveedorId);
        Optional <ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");
        log.info("Finaliza proceso de consultar todos los servicios del proveedor con id = {0}", proveedorId);
        return proveedorEntity.get().getServicios();
    }

    @Transactional
    public ServicioEntity getServicio(Long proveedorId, Long servicioId) throws EntityNotFoundException, IllegalOperationException{
        log.info("Inicia proceso de consultar un servicio del proveedor con id = {0}", proveedorId);
        Optional <ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
        if (servicioEntity.isEmpty())
            throw new EntityNotFoundException("SERVICIO_NOT_FOUND");
        Optional <ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");
        if (!proveedorEntity.get().getServicios().contains(servicioEntity.get()))
            throw new IllegalOperationException("The service is not associated to the provider");
        log.info("Finaliza proceso de consultar un servicio del proveedor con id = {0}", proveedorId);
        return servicioEntity.get();
    }
    @Transactional
    public List<ServicioEntity> replaceServicios(Long proveedorId, List<ServicioEntity> list) throws EntityNotFoundException{
        log.info("Inicia proceso de reemplazar los servicios del proveedor con id = {0}", proveedorId);
        Optional <ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");
        for (ServicioEntity servicio : list) {
            Optional <ServicioEntity> servicioEntity = servicioRepository.findById(servicio.getId());
            if (servicioEntity.isEmpty())
                throw new EntityNotFoundException("SERVICIO_NOT_FOUND");
            if (!proveedorEntity.get().getServicios().contains(servicioEntity.get()))
                proveedorEntity.get().getServicios().add(servicioEntity.get());
        }
        log.info("Termina proceso de reemplazar los servicios del proveedor con id = {0}", proveedorId);
        return proveedorEntity.get().getServicios();
    }
    @Transactional
    public void removeServicio(Long proveedorId, Long servicioId) throws EntityNotFoundException{
        log.info("Inicia proceso de borrar un servicio del proveedor con id = {0}", proveedorId);
        Optional <ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
        if (servicioEntity.isEmpty())
            throw new EntityNotFoundException("SERVICIO_NOT_FOUND");
        Optional <ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");
        proveedorEntity.get().getServicios().remove(servicioEntity.get());
        log.info("Termina proceso de borrar un servicio del proveedor con id = {0}", proveedorId);
    }


}