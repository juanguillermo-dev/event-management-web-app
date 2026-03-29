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
public class ServicioProveedorService {

    @Autowired
	private ServicioRepositorio servicioRepository;

	@Autowired
	private ProveedorRepository proveedorRepository;

    @Transactional
	public ProveedorEntity addProveedor(Long servicioId, Long proveedorId) throws EntityNotFoundException {
		log.info("Inicia proceso de asociarle un proveedor al servicio con id = {0}", servicioId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);

		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		if (proveedorEntity.isEmpty())
			throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");

		proveedorEntity.get().getServicios().add(servicioEntity.get());
		log.info("Termina proceso de asociarle un libro al autor con id = {0}", servicioId);
		return proveedorEntity.get();
	}

    @Transactional
	public ProveedorEntity getproveedor(Long servicioId, Long proveedorId) throws EntityNotFoundException, IllegalOperationException {
		log.info("Inicia proceso de consultar el proveedor con id = {0} del servicio con id = " + servicioId, proveedorId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);

		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		if (proveedorEntity.isEmpty())
			throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");

		log.info("Termina proceso de consultar el proveedor con id = {0} del servicio con id = " + servicioId, proveedorId);
		if (!proveedorEntity.get().getServicios().contains(servicioEntity.get()))
			throw new IllegalOperationException("The proveedor is not associated to the servicio");
		
		return proveedorEntity.get();
	}
    
    @Transactional
	public List<ProveedorEntity> getProveedores(Long servicioId) throws EntityNotFoundException {
		log.info("Inicia proceso de consultar todos los proveedores del servicio con id = {0}", servicioId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		log.info("Termina proceso de consultar todos los proveedores del serviico con id = {0}", servicioId);
		return servicioEntity.get().getProveedores();
	}

    @Transactional
	public List<ProveedorEntity> addProveedores(Long servicioId, List<ProveedorEntity> proveedores) throws EntityNotFoundException {
		log.info("Inicia proceso de reemplazar los proveedores asociados al servicio con id = {0}", servicioId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		for (ProveedorEntity proveedor : proveedores) {
			Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedor.getId());
			if (proveedorEntity.isEmpty())
				throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");

			if (!proveedorEntity.get().getServicios().contains(servicioEntity.get()))
				proveedorEntity.get().getServicios().add(servicioEntity.get());
		}
		log.info("Finaliza proceso de reemplazar los proveedores asociados al servicio con id = {0}", servicioId);
		servicioEntity.get().setProveedores(proveedores);
		return servicioEntity.get().getProveedores();
	}

    @Transactional
	public void removeProveedor(Long servicioId, Long proveedorId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar un proveedor del servicio con id = {0}", servicioId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
		if (proveedorEntity.isEmpty())
			throw new EntityNotFoundException("PROVEEDOR_NOT_FOUND");

		proveedorEntity.get().getServicios().remove(servicioEntity.get());
		servicioEntity.get().getProveedores().remove(proveedorEntity.get());
		log.info("Finaliza proceso de borrar un libro del author con id = {0}", servicioId);
	}

}
