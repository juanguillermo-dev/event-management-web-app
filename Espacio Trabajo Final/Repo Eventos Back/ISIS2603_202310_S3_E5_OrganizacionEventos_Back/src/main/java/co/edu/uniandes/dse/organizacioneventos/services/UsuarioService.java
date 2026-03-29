package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.UsuarioEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.repositories.EventoRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    EventoRepository eventoRepository;



    @Transactional
    public UsuarioEntity createUsuario(UsuarioEntity usuario) throws IllegalOperationException {
        log.info("Inicia proceso de creación del evento");

        if (usuario.getEventos() == null)
            throw new IllegalOperationException("El evento es null");

        log.info("Termina creacion evento");
        return usuarioRepository.save(usuario);
    }


    @Transactional
    public List<UsuarioEntity> getUsuarios() {
        log.info("Inicia proceso de consultar todos los usuarios");
        return usuarioRepository.findAll();
    
    }

    
    @Transactional
    public UsuarioEntity getUsuario(Long usuarioId) throws EntityNotFoundException {
        log.info("Inicia proceso de consultar el uasuario con id = {0}", usuarioId);

        Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
        if (usuarioEntity.isEmpty())
            throw new EntityNotFoundException("Usuario_Not_Found");

        log.info("Termina proceso de consultar el usuario con id = {0}", usuarioId);
        
        return usuarioEntity.get();
    }

    
    @Transactional
    public UsuarioEntity updateUsuario(Long usuarioId,UsuarioEntity usuario) throws EntityNotFoundException{

        log.info("Inicia proceso de actualizar el usuario con id = {0}", usuarioId);
        Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
        if (usuarioEntity.isEmpty())
            throw new EntityNotFoundException("Usuario_Not_Found");

        log.info("Termina proceso de actualizar el usuario con id = {0}", usuarioId);
        usuario.setId(usuarioId); 

        log.info("Termina actualizacion del usuario {0}", usuarioId);
        return usuarioRepository.save(usuario);
    }


    @Transactional
    public void deleteUsuario(Long usuarioId) throws EntityNotFoundException {
        log.info("Inicia proceso de borrar el usuario con id = {0}", usuarioId);
        Optional<UsuarioEntity> usuarioEntity = usuarioRepository.findById(usuarioId);
        if (usuarioEntity.isEmpty())
            throw new EntityNotFoundException("Usuario_Not_Found");

        usuarioRepository.deleteById(usuarioId);
        log.info("Termina proceso de borrar el usuario con id = {0}", usuarioId);
    }







    
}

