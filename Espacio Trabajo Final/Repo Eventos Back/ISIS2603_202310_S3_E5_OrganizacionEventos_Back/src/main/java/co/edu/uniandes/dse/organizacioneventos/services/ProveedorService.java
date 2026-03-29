package co.edu.uniandes.dse.organizacioneventos.services;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.repositories.ProveedorRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.ServicioRepositorio;
import co.edu.uniandes.dse.organizacioneventos.repositories.UbicacionRepository;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.repositories.ComentarioRepository;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;

import java.util.Optional;

import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;


@Slf4j
@Service
public class ProveedorService {

    @Autowired
    ProveedorRepository proveedorRepository;

    @Autowired
    ServicioRepositorio servicioRepository;

    @Autowired 
    UbicacionRepository ubicacionRepository;

    @Autowired 
    ComentarioRepository comentariosRepository;

    @Transactional
    public ProveedorEntity createProveedor(ProveedorEntity proveedorEntity)throws IllegalOperationException {
        log.info("Inicia creacion proveedor");
        if (proveedorEntity.getServicios() == null)
            throw new IllegalOperationException("El servicio es null");
            
        if (proveedorEntity.getUbicaciones() == null)
            throw new IllegalOperationException("El servicio es null");

        log.info("Termina creacion proveedor");

        return proveedorRepository.save(proveedorEntity);
    }
    
    @Transactional
    public ProveedorEntity getProveedor(Long proveedorId) throws EntityNotFoundException{
        log.info("Inicia proceso de consultar el proveedor con id = {0}", proveedorId);

        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);

        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("El proveedor no existe");

        log.info("Termina proceso de consultar el proveedor con id = {0}", proveedorId);
        return proveedorEntity.get();
       
    }
    
    @Transactional
    public ProveedorEntity updateProveedor(Long proveedorId,ProveedorEntity proveedor) throws EntityNotFoundException{
        log.info("Inicia proceso de actualizar el proveedor con id = {0}", proveedorId);
        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("El proveedor no existe");

        log.info("Termina proceso de actualizar el proveedor con id = {0}", proveedorId);
        proveedor.setId(proveedorId);

        log.info("Termina actualizacion del proveedor {0}", proveedorId);
        return proveedorRepository.save(proveedor);
       
    }
    @Transactional
    public void deleteProveedor(Long proveedorId) throws EntityNotFoundException, IllegalOperationException {
        log.info("Inicia proceso de borrar el proveedor con id = {0}", proveedorId);
        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
        throw new EntityNotFoundException("El proveedor no existe");
        proveedorRepository.deleteById(proveedorId);
        log.info("Termina eliminacion del proveedor {0}", proveedorId);
    }
    @Transactional
    public List<ProveedorEntity> getProveedores() {
        log.info("Inicia consulta de todos los eventos");
        return proveedorRepository.findAll();
    }
}