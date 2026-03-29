package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.edu.uniandes.dse.organizacioneventos.entities.EventoEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UbicacionRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EventoService {
    
    @Autowired
    EventoRepository eventoRepository; 

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    UbicacionRepository ubicacionRepository;

    /**
	 * @param author Objeto de AuthorEntity con los datos nuevos
	 * @return Objeto de AuthorEntity con los datos nuevos y su ID.
	 * @throws IllegalOperationException 
	 */

      //C
      @Transactional
      public EventoEntity createEvento(EventoEntity eventoEntity) throws EntityNotFoundException, IllegalOperationException {
          log.info("Inicia proceso de creación del libro");
        
        if (eventoEntity.getUsuario() == null)
          throw new IllegalOperationException("Usuario is not found");

        Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(eventoEntity.getUsuario().getId());
        if (usuarioEntity.isEmpty())
            throw new IllegalOperationException("Usuario is not valid");
      
        /**
        if (eventoEntity.getUbicacion() == null)
            throw new IllegalOperationException("Ubicacion is not found");

        */
        
        eventoEntity.setUsuario(usuarioEntity.get());
    
        log.info("Termina proceso de creación del libro");
        return eventoRepository.save(eventoEntity);
    }

   
   
    //R
    @Transactional
    public EventoEntity getEvento(Long eventoId) throws EntityNotFoundException {
        log.info("Inicia proceso de consultar el evento con id = {0}", eventoId);

        Optional < EventoEntity > eventoEntity = eventoRepository.findById(eventoId);
        if (eventoEntity.isEmpty())
            throw new EntityNotFoundException("Evento_Not_Found");

        log.info("Termina proceso de consultar el evento con id = {0}", eventoId);
        
        return eventoEntity.get();
    }

    //U
    @Transactional
    public EventoEntity updateEvento (Long eventoId,EventoEntity evento) throws EntityNotFoundException{

        log.info("Inicia proceso de actualizar el evento con id = {0}", eventoId);
        Optional < EventoEntity > eventoEntity = eventoRepository.findById(eventoId);
        if (eventoEntity.isEmpty())
            throw new EntityNotFoundException("Evento_Not_Found");

        log.info("Termina proceso de actualizar el evento con id = {0}", eventoId);
        evento.setId(eventoId); 

        log.info("Termina actualizacion del libro {0}", eventoId);
        return eventoRepository.save(evento);
    }

    //D
    @Transactional
    public void deleteEvento(Long eventoId) throws EntityNotFoundException {
        log.info("Inicia proceso de borrar el evento con id = {0}", eventoId);
        Optional < EventoEntity > eventoEntity = eventoRepository.findById(eventoId);
        if (eventoEntity.isEmpty())
            throw new EntityNotFoundException("Evento_Not_Found");

        eventoRepository.deleteById(eventoId);
        log.info("Termina proceso de borrar el autor con id = {0}", eventoId);
    }


    @Transactional
    public List<EventoEntity> getEventos() {
        log.info("Inicia consulta de todos los eventos");
        return eventoRepository.findAll();
    }


}

