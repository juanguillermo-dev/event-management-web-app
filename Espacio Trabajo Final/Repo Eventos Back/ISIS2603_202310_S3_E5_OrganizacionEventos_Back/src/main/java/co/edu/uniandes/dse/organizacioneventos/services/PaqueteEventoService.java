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
public class PaqueteEventoService {



    @Autowired
	private EventoRepository eventoRepository;

	@Autowired
	private PaqueteRepository paqueteRepository;

	/**
	 * Asocia un Book existente a un Author
	 *
	 * @param paqueteId Identificador de la instancia de Author
	 * @param eventoId   Identificador de la instancia de Book
	 * @return Instancia de BookEntity que fue asociada a Author
	 */

	@Transactional
	public EventoEntity addEvento(Long paqueteId, Long eventoId) throws EntityNotFoundException {
		log.info("Inicia proceso de asociarle un evento al paquete con id = {0}", paqueteId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);

		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.PAQUETE_NOT_FOUND");

		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.EVENTO_NOT_FOUND");

		eventoEntity.get().getPaquetes().add(paqueteEntity.get());
		log.info("Termina proceso de asociarle un evento al paquete con id = {0}", paqueteId);
		return eventoEntity.get();
	}

	/**
	 * Obtiene una colección de instancias de BookEntity asociadas a una instancia
	 * de Author
	 *
	 * @param paquetesId Identificador de la instancia de Author
	 * @return Colección de instancias de BookEntity asociadas a la instancia de
	 *         Author
	 */
	@Transactional
	public List<EventoEntity> getEventos(Long paqueteId) throws EntityNotFoundException {
		log.info("Inicia proceso de consultar todos los eventos con el paquete con id = {0}", paqueteId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.PAQUETE_NOT_FOUND");

		log.info("Termina proceso de consultar todos los eventos con el paquete con id = {0}", paqueteId);
		return paqueteEntity.get().getEventos();
	}

	/**
	 * Obtiene una instancia de BookEntity asociada a una instancia de Author
	 *
	 * @param paquetesId Identificador de la instancia de Author
	 * @param eventosId   Identificador de la instancia de Book
	 * @return La entidadd de Libro del autor
	 */
	@Transactional
	public EventoEntity getEvento(Long paqueteId, Long eventoId) throws EntityNotFoundException, IllegalOperationException {
		log.info("Inicia proceso de consultar el evento con id = {0} con paquete con id = " + paqueteId, eventoId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);

		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.PAQUETE_NOT_FOUND");

		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.EVENTO_NOT_FOUND");

		log.info("Termina proceso de consultar el evento con id = {0} con paquete con id = " + paqueteId, eventoId);
		if (!eventoEntity.get().getPaquetes().contains(paqueteEntity.get()))
			throw new IllegalOperationException("El evento no se asocia al paquete.");
		
		return eventoEntity.get();
	}

	/**
	 * Remplaza las instancias de Book asociadas a una instancia de Author
	 *
	 * @param paqueteId Identificador de la instancia de Author
	 * @param eventos    Colección de instancias de BookEntity a asociar a instancia
	 *                 de Author
	 * @return Nueva colección de BookEntity asociada a la instancia de Author
	 */
	@Transactional
	public List<EventoEntity> addEventos(Long paqueteId, List<EventoEntity> eventos) throws EntityNotFoundException {
		log.info("Inicia proceso de reemplazar los eventos asociados al paquete con id = {0}", paqueteId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.PAQUETE_NOT_FOUND");

		for (EventoEntity evento : eventos) {
			Optional<EventoEntity> eventoEntity = eventoRepository.findById(evento.getId());
			if (eventoEntity.isEmpty())
				throw new EntityNotFoundException("ErrorMessage.EVENTO_NOT_FOUND");

			if (!eventoEntity.get().getPaquetes().contains(paqueteEntity.get()))
				eventoEntity.get().getPaquetes().add(paqueteEntity.get());
		}
		log.info("Finaliza proceso de reemplazar los eventos asociados al paquete con id = {0}", paqueteId);
		paqueteEntity.get().setEventos(eventos);
		return paqueteEntity.get().getEventos();
	}

	/**
	 * Desasocia un Book existente de un Author existente
	 *
	 * @param paquetesId Identificador de la instancia de Author
	 * @param eventosId   Identificador de la instancia de Book
	 */
	@Transactional
	public void removeEvento(Long paqueteId, Long eventoId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar un evento con el paquete con id = {0}", paqueteId);
		Optional<PaqueteEntity> paqueteEntity = paqueteRepository.findById(paqueteId);
		if (paqueteEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.PAQUETE_NOT_FOUND");

		Optional<EventoEntity> eventoEntity = eventoRepository.findById(eventoId);
		if (eventoEntity.isEmpty())
			throw new EntityNotFoundException("ErrorMessage.EVENTO_NOT_FOUND");

		eventoEntity.get().getPaquetes().remove(paqueteEntity.get());
		paqueteEntity.get().getEventos().remove(eventoEntity.get());
		log.info("Finaliza proceso de borrar un evento con el paquete con id = {0}", paqueteId);
	}



    
}
