package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.ServicioRepositorio;
import co.edu.uniandes.dse.organizacioneventos.repositories.PaqueteRepository;
import lombok.extern.slf4j.Slf4j;



@Slf4j
@Service
public class PaqueteServicioService {


    @Autowired
	private PaqueteRepository paqueteRepository;

	@Autowired
	private ServicioRepositorio servicioRepository;
	
	/**
	 * Asocia un Author existente a un Book
	 *
	 * @param paqueteId   Identificador de la instancia de Book
	 * @param servicioId Identificador de la instancia de Author
	 * @return Instancia de AuthorEntity que fue asociada a Book
	 */
	@Transactional
	public ServicioEntity addServicio(Long paqueteId, Long servicioId) throws EntityNotFoundException {
		log.info("Inicia proceso de asociarle un servico al paquete con id = {0}", paqueteId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("PAQUETE_NOT_FOUND");

		paqueteEntity.get().getServicios().add(servicioEntity.get());
		log.info("Termina proceso de asociarle un servico al paquete con id = {0}", paqueteId);
		return servicioEntity.get();
	}

	/**
	 * Obtiene una colección de instancias de AuthorEntity asociadas a una instancia
	 * de Book
	 *
	 * @param paqueteId Identificador de la instancia de Book
	 * @return Colección de instancias de AuthorEntity asociadas a la instancia de
	 *         Book
	 */
	@Transactional
	public List<ServicioEntity> getServicios(Long paqueteId) throws EntityNotFoundException {
		log.info("Inicia proceso de consultar todos los servicios del paquete con id = {0}", paqueteId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.PAQUETE_NOT_FOUND");
		log.info("Finaliza proceso de consultar todos los servicios del paquete con id = {0}", paqueteId);
		return paqueteEntity.get().getServicios();
	}

	/**
	 * Obtiene una instancia de AuthorEntity asociada a una instancia de Book
	 *
	 * @param paqueteId   Identificador de la instancia de Book
	 * @param servicioId Identificador de la instancia de Author
	 * @return La entidad del Autor asociada al libro
	 */
	@Transactional
	public ServicioEntity getServicio(Long paqueteId, Long servicioId) throws EntityNotFoundException, IllegalOperationException {
		log.info("Inicia proceso de consultar un servicio del paquete con id = {0}", paqueteId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);

		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.PAQUETE_NOT_FOUND");
		log.info("Termina proceso de consultar un servicio del paquete con id = {0}", paqueteId);
		if (!paqueteEntity.get().getServicios().contains(servicioEntity.get()))
			throw new IllegalOperationException("El servico no se asocia con el paquete.");
		
		return servicioEntity.get();
	}




    @Transactional
	public List<ServicioEntity> addServicios(Long paqueteId, List<ServicioEntity> servicios) throws EntityNotFoundException {
		log.info("Inicia proceso de reemplazar los servicios asociados al paquete con id = {0}", paqueteId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("PAQUETE_NOT_FOUND");

		for (ServicioEntity servicio : servicios) {
			Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicio.getId());
			if (servicioEntity.isEmpty())
				throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

			if (!servicioEntity.get().getPaquetes().contains(paqueteEntity.get()))
				servicioEntity.get().getPaquetes().add(paqueteEntity.get());
		}
		log.info("Finaliza proceso de reemplazar los servicios asociados al paquete con id = {0}", paqueteId);
		paqueteEntity.get().setServicios(servicios);
		return paqueteEntity.get().getServicios();
	}



	@Transactional
	/**
	 * Remplaza las instancias de Author asociadas a una instancia de Book
	 *
	 * @param paqueteId Identificador de la instancia de Book
	 * @param list    Colección de instancias de AuthorEntity a asociar a instancia
	 *                de Book
	 * @return Nueva colección de AuthorEntity asociada a la instancia de Book
	 */
	public List<ServicioEntity> replaceServicios(Long paqueteId, List<ServicioEntity> list) throws EntityNotFoundException {
		log.info("Inicia proceso de reemplazar los servicios del paquete con id = {0}", paqueteId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("PAQUETE_NOT_FOUND");

		for (ServicioEntity servicio : list) {
			Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicio.getId());
			if (servicioEntity.isEmpty())
				throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

			if (!paqueteEntity.get().getServicios().contains(servicioEntity.get()))
				paqueteEntity.get().getServicios().add(servicioEntity.get());
		}
		log.info("Termina proceso de reemplazar los servicios del paquete con id = {0}", paqueteId);
		return getServicios(paqueteId);
	}

	@Transactional
	/**
	 * Desasocia un Author existente de un Book existente
	 *
	 * @param paqueteId   Identificador de la instancia de Book
	 * @param servicioId Identificador de la instancia de Author
	 */
	public void removeServicio(Long paqueteId, Long servicioId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar un servicio del paquete con id = {0}", paqueteId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);

		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("SERVICIO_NOT_FOUND");

		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("PAQUETE_NOT_FOUND");

		paqueteEntity.get().getServicios().remove(servicioEntity.get());

		log.info("Termina proceso de borrar un servicio del paquete con id = {0}", paqueteId);
	}



    
}
