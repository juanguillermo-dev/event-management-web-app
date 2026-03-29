package co.edu.uniandes.dse.organizacioneventos.services;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.ComentarioEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.repositories.ComentarioRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.ProveedorRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ComentarioService {
 
    @Autowired
    ComentarioRepository comentarioRepository;

    @Autowired
    ProveedorRepository proveedorRepository;


    @Transactional
    public ComentarioEntity createComentario(Long proveedorId, ComentarioEntity comentarioEntity)throws EntityNotFoundException{
        log.info("Inicia creacion comentario");
        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("El proveedor no es encontrado");

        comentarioEntity.setProveedor(proveedorEntity.get());
        log.info("Termina creacion comentario");
        return comentarioRepository.save(comentarioEntity);
    }

    @Transactional
    public List<ComentarioEntity> getComentarios(Long proveedorId) throws EntityNotFoundException{
        log.info("Inicia consulta de todos los comentarios");
        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if(proveedorEntity.isEmpty())
            throw new EntityNotFoundException("El proveedor es empty");
        return proveedorEntity.get().getComentarios();
    }

    @Transactional
	public ComentarioEntity getComentario(Long proveedorId, Long comentarioId) throws EntityNotFoundException {
		log.info("Inicia proceso de consultar el comentario con id = {0} del proveedor con id = " + proveedorId,
				comentarioId);
		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
		if (proveedorEntity.isEmpty())
			throw new EntityNotFoundException("Proveedor not found");

		Optional<ComentarioEntity> comentarioEntity = comentarioRepository.findById(comentarioId);
        if (comentarioEntity.isEmpty())
            throw new EntityNotFoundException("Comentario not found");

		log.info("Termina proceso de consultar el comentario con id = {0} del proveedor con id = " + proveedorId,
				comentarioId);
		return comentarioRepository.getById(comentarioId);
	}

    @Transactional
	public ComentarioEntity updateComentario(Long proveedorId, Long comentarioId, ComentarioEntity comentario) throws EntityNotFoundException {
		log.info("Inicia proceso de actualizar el comentario con id = {0} del proveedor con id = " + proveedorId,
				comentarioId);
		Optional<ComentarioEntity> comentarioEntity = comentarioRepository.findById(comentarioId);
		if (comentarioEntity.isEmpty())
			throw new EntityNotFoundException("Comentario not found");

		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
		if (proveedorEntity.isEmpty())
			throw new EntityNotFoundException("Proveedor not found");

		comentario.setId(comentarioId);
		comentario.setProveedor(proveedorEntity.get());
		log.info("Termina proceso de actualizar el comentario con id = {0} del proveedor con id = " + proveedorId,
				comentarioId);
		return comentarioRepository.save(comentario);
	}


    @Transactional
	public void deleteComentario(Long proveedorId, Long comentarioId) throws EntityNotFoundException {
		log.info("Inicia proceso de borrar el comentario con id = {0} del proveedor con id = " + proveedorId,
				comentarioId);
		Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
		if (proveedorEntity.isEmpty())
			throw new EntityNotFoundException("Proveedor not found");

		ComentarioEntity comentario = getComentario(proveedorId, comentarioId);
		if (comentario == null) {
			throw new EntityNotFoundException("Comentario not found");
		}
		comentarioRepository.deleteById(comentarioId);
		log.info("Termina proceso de borrar el comentario con id = {0} del proveedor con id = " + proveedorId,
				comentarioId);
	}
}
