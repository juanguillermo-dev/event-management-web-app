package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.ProveedorRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UbicacionRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProveedorUbicacionService {

    @Autowired
    private ProveedorRepository proveedorRepository;

    @Autowired
    private UbicacionRepository ubicacionRepository;


	/**
	 * Agregar una ubicación al proveedor
	 *
	 * @param ubicacionId      El id ubicacion a guardar
	 * @param editorialId El id de la proveedor en la cual se va a guardar el ubicación.
	 * @return El ubicacion creado.
	 * @throws EntityNotFoundException 
	 */

	 @Transactional
	 public UbicacionEntity addUbicacionToProveedor(Long ubicacionId, Long proveedorId) throws EntityNotFoundException{
		 log.info("Inicia agregacion de la ubicacion {0} al proveedor {1}", ubicacionId, proveedorId);
 
		 Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
		 if (proveedorEntity.isEmpty())
			 throw new EntityNotFoundException("El proveedor es empty");
 
		 Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
		 if (ubicacionEntity.isEmpty())
			 throw new EntityNotFoundException("La ubicacion es empty");
 
		 ubicacionEntity.get().setProveedor(proveedorEntity.get());
 
		 log.info("Termina agregacion de la ubicacion {0} al proveedor {1}", ubicacionId, proveedorId);
		 return ubicacionEntity.get();
	 }
	@Transactional
	public List<UbicacionEntity> getUbicaciones(Long proveedorId) throws EntityNotFoundException{
		log.info("Inicia proceso de consultar las ubicaciones asociadas a la editorial con id = {0}", proveedorId);

		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);

		if(proveedorEntity.isEmpty())
			throw new EntityNotFoundException("Proveedor not found");

			return proveedorEntity.get().getUbicaciones();
	}

	@Transactional
	public UbicacionEntity getUbicacion(Long proveedorId, Long ubicacionId) throws EntityNotFoundException, IllegalOperationException{
		log.info("Inicia proceso de consultar la ubicacion con id ={0} del proveedor con id = {0} ",proveedorId);
		Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
		if(ubicacionEntity.isEmpty())
			throw new EntityNotFoundException("Ubicacion not found");
		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
		if (proveedorEntity.isEmpty())
			throw new EntityNotFoundException("Proveedor not found");
		if (!proveedorEntity.get().getUbicaciones().contains(ubicacionEntity.get()))
			throw new IllegalOperationException("The ubicacion is not associated to the provider");
		log.info("Termina proceso de consultar la ubicación con id = {0} del proveedor con id = {0} ",proveedorId);
		return ubicacionEntity.get();
	}
	
	@Transactional
	public List<UbicacionEntity> replaceUbicaciones(Long proveedorId, List<UbicacionEntity> ubicaciones) throws EntityNotFoundException{
		log.info("Inicia proceso de actualizar el proveedor con id ={0} ",proveedorId);

		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
		if(proveedorEntity.isEmpty())
			throw new EntityNotFoundException("Proveedor not found");
		
			for (UbicacionEntity ubicacion : ubicaciones){
				Optional<UbicacionEntity> u = ubicacionRepository.findById(ubicacion.getId());
				if (u.isEmpty())
					throw new EntityNotFoundException("Ubicacion not found");
				u.get().setProveedor(proveedorEntity.get());
			}
		return ubicaciones;
	}
	@Transactional
    public void removeUbicacion(Long proveedorId, Long ubicacionId) throws EntityNotFoundException{
        log.info("Inicia proceso de borrar una ubicacion del proveedor con id = {0}", proveedorId);
        Optional <UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("UBICACION_NOT_FOUND");
        Optional <ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");
        proveedorEntity.get().getUbicaciones().remove(ubicacionEntity.get());
        log.info("Termina proceso de borrar una ubicacion del proveedor con id = {0}", proveedorId);
    }
}
