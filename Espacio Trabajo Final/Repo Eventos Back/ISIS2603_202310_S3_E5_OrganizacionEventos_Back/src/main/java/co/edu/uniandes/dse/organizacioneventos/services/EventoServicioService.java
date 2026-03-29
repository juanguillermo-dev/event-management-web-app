package co.edu.uniandes.dse.organizacioneventos.services;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ServicioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.ServicioRepositorio;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EventoServicioService {

	@Autowired
	private EventoRepository eventoRepository;

	@Autowired
	private ServicioRepositorio servicioRepository;
	
	/**
	 * Asocia un Servicio existente a un Evento
	 *
	 * @param eventoId   Identificador de la instancia de evento
	 * @param servicioId Identificador de la instancia de servicio
	 * @return Instancia de ServicioEntity que fue asociada a evento
	 */

	@Transactional
	public ServicioEntity addServicio(Long eventoId, Long servicioId) throws EntityNotFoundException {
		log.info("Inicia proceso de asociarle un servicio al evento con id = {0}", eventoId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("Servicio not found");

		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		eventoEntity.get().getServicios().add(servicioEntity.get());
		log.info("Termina proceso de asociarle un servicio al evento con id = {0}", eventoId);
		return servicioEntity.get();
	}

	/**
	 * Obtiene una colección de instancias de ServicioEntity asociadas a una instancia
	 * de evento
	 *
	 * @param eventoId Identificador de la instancia de evento
	 * @return Colección de instancias de ServicioEntity asociadas a la instancia de
	 *         evento
	 */
	@Transactional
	public List<ServicioEntity> getServicios(Long eventoId) throws EntityNotFoundException {
		log.info("Inicia proceso de consultar todos los servicios del evento con id = {0}", eventoId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");
		log.info("Finaliza proceso de consultar todos los servicios del evento con id = {0}", eventoId);
		return eventoEntity.get().getServicios();
	}

	/**
	 * Obtiene una instancia de ServicioEntity asociada a una instancia de evento
	 *
	 * @param eventoId   Identificador de la instancia de evento
	 * @param servicioId Identificador de la instancia de servicio
	 * @return La entidad del Servicio asociada al evento
	 */
	@Transactional
	public ServicioEntity getServicio(Long eventoId, Long servicioId)
			throws EntityNotFoundException, IllegalOperationException {
		log.info("Inicia proceso de consultar un servicio del evento con id = {0}", eventoId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("Servicio not found");

		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		log.info("Termina proceso de consultar un servicio del evento con id = {0}", eventoId);
		if (!eventoEntity.get().getServicios().contains(servicioEntity.get()))
			throw new IllegalOperationException("The service is not associated to the event");
		
		return servicioEntity.get();
	}

	@Transactional
	/**
	 * Remplaza las instancias de Servicio asociadas a una instancia de evento
	 *
	 * @param eventoId Identificador de la instancia de evento
	 * @param list    Colección de instancias de ServicioEntity a asociar a instancia
	 *                de evento
	 * @return Nueva colección de ServicioEntity asociada a la instancia de evento
	 */
	public List<ServicioEntity> replaceServicios(Long eventoId, List<ServicioEntity> list) throws EntityNotFoundException {
		log.info("Inicia proceso de reemplazar los servicios del evento con id = {0}", eventoId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
            throw new EntityNotFoundException("Evento not found");

		for (ServicioEntity author : list) {
			Optional<ServicioEntity> servicioEntity = servicioRepository.findById(author.getId());
			if (servicioEntity.isEmpty())
                throw new EntityNotFoundException("Servicio not found");

			if (!eventoEntity.get().getServicios().contains(servicioEntity.get()))
                eventoEntity.get().getServicios().add(servicioEntity.get());
		}
		log.info("Termina proceso de reemplazar los servicios del evento con id = {0}", eventoId);
		return getServicios(eventoId);
	}

	@Transactional
	/**
	 * Desasocia un Servicio existente de un evento existente
	 *
	 * @param eventoId   Identificador de la instancia de evento
	 * @param servicioId Identificador de la instancia de servicio
	 */
	public void removeServicio(Long eventoId, Long servicioId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar un servicio del evento con id = {0}", eventoId);
		Optional<ServicioEntity> servicioEntity = servicioRepository.findById(servicioId);
		if (servicioEntity.isEmpty())
			throw new EntityNotFoundException("Servicio not found");

		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		eventoEntity.get().getServicios().remove(servicioEntity.get());

		log.info("Termina proceso de borrar un servicio del evento con id = {0}", eventoId);
	}

}
