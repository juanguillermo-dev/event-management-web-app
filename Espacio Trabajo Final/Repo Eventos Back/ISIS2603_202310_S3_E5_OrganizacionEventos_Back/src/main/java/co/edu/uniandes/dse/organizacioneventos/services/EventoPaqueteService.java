package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.PaqueteEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.PaqueteRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service

public class EventoPaqueteService {
    
    @Autowired
	private EventoRepository eventoRepository;

	@Autowired
	private PaqueteRepository paqueteRepository;
	
	/**
	 * Asocia un paquete existente a un Evento
	 *
	 * @param eventoId   Identificador de la instancia de evento
	 * @param servicioId Identificador de la instancia de paquete
	 * @return Instancia de PaqueteEntity que fue asociada a evento
	 */

	@Transactional
	public PaqueteEntity addPaquete(Long eventoId, Long paqueteId) throws EntityNotFoundException {
		log.info("Inicia proceso de asociarle un Paquete al evento con id = {0}", eventoId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("Paquete not found");

		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		eventoEntity.get().getPaquetes().add(paqueteEntity.get());
		log.info("Termina proceso de asociarle un Paquete al evento con id = {0}", eventoId);
		return paqueteEntity.get();
	}

	/**
	 * Obtiene una colección de instancias de PaqueteEntity asociadas a una instancia
	 * de evento
	 *
	 * @param eventoId Identificador de la instancia de evento
	 * @return Colección de instancias de PaqueteEntity asociadas a la instancia de
	 *         evento
	 */
	@Transactional
	public List<PaqueteEntity> getPaquetes(Long eventoId) throws EntityNotFoundException {
		log.info("Inicia proceso de consultar todos los Paquetes del evento con id = {0}", eventoId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");
		log.info("Finaliza proceso de consultar todos los Paquetes del evento con id = {0}", eventoId);
		return eventoEntity.get().getPaquetes();
	}

	/**
	 * Obtiene una instancia de PaqueteEntity asociada a una instancia de evento
	 *
	 * @param eventoId   Identificador de la instancia de evento
	 * @param servicioId Identificador de la instancia de servicio
	 * @return La entidad del Servicio asociada al evento
	 */
	@Transactional
	public PaqueteEntity getPaquete(Long eventoId, Long paqueteId)
			throws EntityNotFoundException, IllegalOperationException {
		log.info("Inicia proceso de consultar un Paquete del evento con id = {0}", eventoId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("Paquete not found");

		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		log.info("Termina proceso de consultar un Paquete del evento con id = {0}", eventoId);
		if (!eventoEntity.get().getPaquetes().contains(paqueteEntity.get()))
			throw new IllegalOperationException("The paquete is not associated to the event");
		
		return paqueteEntity.get();
	}

	@Transactional
	/**
	 * Remplaza las instancias de paquete asociadas a una instancia de evento
	 *
	 * @param eventoId Identificador de la instancia de evento
	 * @param list    Colección de instancias de paqueteEntity a asociar a instancia
	 *                de evento
	 * @return Nueva colección de paqueteEntity asociada a la instancia de evento
	 */
	public List<PaqueteEntity> replacePaquetes(Long eventoId, List<PaqueteEntity> list) throws EntityNotFoundException {
		log.info("Inicia proceso de reemplazar los Paquete del evento con id = {0}", eventoId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
            throw new EntityNotFoundException("Evento not found");

		for (PaqueteEntity author : list) {
			Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(author.getId());
			if (paqueteEntity.isEmpty())
                throw new EntityNotFoundException("Paquete not found");

			if (!eventoEntity.get().getPaquetes().contains(paqueteEntity.get()))
                eventoEntity.get().getPaquetes().add(paqueteEntity.get());
		}
		log.info("Termina proceso de reemplazar los servicios del evento con id = {0}", eventoId);
		return getPaquetes(eventoId);
	}

	@Transactional
	/**
	 * Desasocia un Servicio existente de un evento existente
	 *
	 * @param eventoId   Identificador de la instancia de evento
	 * @param servicioId Identificador de la instancia de paquete
	 */
	public void removePaquete(Long eventoId, Long paqueteId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar un servicio del evento con id = {0}", eventoId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("Paquete not found");

		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("Evento not found");

		eventoEntity.get().getPaquetes().remove(paqueteEntity.get());

		log.info("Termina proceso de borrar un servicio del evento con id = {0}", eventoId);
	}

}
