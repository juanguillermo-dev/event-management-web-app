package co.edu.uniandes.dse.organizacioneventos.controllers;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import co.edu.uniandes.dse.organizacioneventos.dto.ProveedorDTO;
import co.edu.uniandes.dse.organizacioneventos.dto.ProveedorDetailDTO;
import co.edu.uniandes.dse.organizacioneventos.entities.ProveedorEntity;
import co.edu.uniandes.dse.organizacioneventos.exceptions.EntityNotFoundException;
import co.edu.uniandes.dse.organizacioneventos.exceptions.IllegalOperationException;
import co.edu.uniandes.dse.organizacioneventos.services.ProveedorService;

@RestController
@RequestMapping("/proveedores")
public class ProveedorController {
    
    @Autowired
    private ProveedorService proveedorService;

    @Autowired
    private ModelMapper modelMapper;

    /**
	 * Busca y devuelve todos los proveedores que existen en la aplicacion.
	 *
	 * @return JSONArray {@link ProveedorDetailDTO} - Los proveedores encontrados en la
	 *         aplicación. Si no hay ninguno retorna una lista vacía.
	 */
    @GetMapping
    @ResponseStatus(code = HttpStatus.OK)
    public List<ProveedorDetailDTO> findAllProveedores() {
        List<ProveedorEntity> proveedorEntities = proveedorService.getProveedores();
        return modelMapper.map(proveedorEntities, new TypeToken<List<ProveedorDetailDTO>>() {
        }.getType());
    }
    /**
	 * Busca el proveedor con el id asociado recibido en la URL y lo devuelve.
	 *
	 * @param proveedorId Identificador del proveedor que se esta buscando. Este debe ser una
	 *               cadena de dígitos.
	 * @return JSON {@link ProveedorDetailDTO} - El proveedor buscado
	 */
    @GetMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public ProveedorDetailDTO findOne(@PathVariable("id") Long proveedorId) throws EntityNotFoundException {
        ProveedorEntity proveedorEntity = proveedorService.getProveedor(proveedorId);
        return modelMapper.map(proveedorEntity, ProveedorDetailDTO.class);
    }
    /**
	 * Crea un nuevo proveedor con la informacion que se recibe en el cuerpo de la
	 * petición y se regresa un objeto identico con un id auto-generado por la base
	 * de datos.
	 *
	 * @param proveedorDTO {@link ProveedorDTO} - EL proveedor que se desea guardar.
	 * @return JSON {@link ProveedorDTO} - El proveedor guardado con el atributo id
	 *         autogenerado.
	 */
    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public ProveedorDTO create(@RequestBody ProveedorDTO proveedorDTO) throws IllegalOperationException, EntityNotFoundException {
        ProveedorEntity proveedorEntity = proveedorService.createProveedor(modelMapper.map(proveedorDTO, ProveedorEntity.class));
        return modelMapper.map(proveedorEntity, ProveedorDTO.class);
    }

    @PutMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public ProveedorDTO update(@PathVariable("id") Long id, @RequestBody ProveedorDTO proveedorDTO)
            throws EntityNotFoundException, IllegalOperationException {
        ProveedorEntity proveedorEntity = proveedorService.updateProveedor(id, modelMapper.map(proveedorDTO, ProveedorEntity.class));
        return modelMapper.map(proveedorEntity, ProveedorDTO.class);
    }
    
    @DeleteMapping(value = "/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) throws EntityNotFoundException, IllegalOperationException {
        proveedorService.deleteProveedor(id);
    }
    
}
