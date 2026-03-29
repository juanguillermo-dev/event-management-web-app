package co.edu.uniandes.dse.organizacioneventos.services;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uniandes.dse.organizacioneventos.entities.UbicacionEntity;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.repositories.UbicacionRepository;
import co.edu.uniandes.dse.organizacioneventos.repositories.ProveedorRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UbicacionProveedorService {

    @Autowired
    private ProveedorRepository proveedorRepository;

    @Autowired
    private UbicacionRepository ubicacionRepository;

    @Transactional
    public ProveedorEntity addUbicacionToProveedor(Long ubicacionId, Long proveedorId) throws EntityNotFoundException{
        log.info("Inicia agregacion de la ubicacion {0} al proveedor {1}", ubicacionId, proveedorId);

        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("El proveedor es empty");

        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("La ubicacion es empty");

        ubicacionEntity.get().setProveedor(proveedorEntity.get());

        log.info("Termina agregacion de la ubicacion {0} al proveedor {1}", ubicacionId, proveedorId);
        return proveedorEntity.get();
    }

    @Transactional
    public ProveedorEntity getProveedorDeUnaUbicacion(Long ubicacionId) throws EntityNotFoundException{
        log.info("Inicia consulta del proveedor con ubicacion {0}", ubicacionId);

        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("La ubicacion es empty");

        ProveedorEntity proveedorEntity = ubicacionEntity.get().getProveedor();
        if (proveedorEntity == null)
            throw new EntityNotFoundException("El proveedor es null");

        log.info("Termina consulta del proveedro con ubicacion {0}", ubicacionId);
        return proveedorEntity;
    }

    @Transactional
    public ProveedorEntity cambiarProveedorDeUbicacion (Long proveedorId, Long ubicacionId) throws EntityNotFoundException {
        log.info("Inicia cambio de la ubicacion {0} al proveedor {1}", ubicacionId, proveedorId);

        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(proveedorId);
        if (proveedorEntity.isEmpty())
            throw new EntityNotFoundException("El proveedor es empty");

        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("La ubicacion es empty");

        ubicacionEntity.get().setProveedor(proveedorEntity.get());

        log.info("Termina cambio de la ubicacion {0} al proveedor {1}", ubicacionId, proveedorId);
        return proveedorEntity.get();
    }

    @Transactional
    public void quitarleProveedorAUbicacion(Long ubicacionId) throws EntityNotFoundException{
        log.info("Inicia eliminacion del proveedor de la ubicacion {0}", ubicacionId);

        Optional<UbicacionEntity> ubicacionEntity = ubicacionRepository.findById(ubicacionId);
        if (ubicacionEntity.isEmpty())
            throw new EntityNotFoundException("La ubicacion es empty");

        if (ubicacionEntity.get().getProveedor() == null)
            throw new EntityNotFoundException("La ubicacion no tiene proveedor");

        Optional<ProveedorEntity> proveedorEntity = proveedorRepository.findById(ubicacionEntity.get().getProveedor().getId());
        proveedorEntity.ifPresent(proveedor -> {
            ubicacionEntity.get().setProveedor(null);
            proveedor.getUbicaciones().remove(ubicacionEntity.get());
        });
        log.info("Termina eliminacion del proveedor de la ubicacion {0}", ubicacionId);
    }

}