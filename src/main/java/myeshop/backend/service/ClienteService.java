package myeshop.backend.service;

import myeshop.backend.dto.ClienteRegistroDTO;
import myeshop.backend.dto.ClienteRespuestaDTO;
import myeshop.backend.model.Cliente;
import myeshop.backend.model.DatosFiscales;
import myeshop.backend.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Capa de servicio encargada de la lógica de negocio para la gestión de clientes.
 * Gestiona el registro de usuarios asegurando la integridad de los datos fiscales
 * y validando que no existan duplicados por NIF en el sistema.
 * * @author Alejandro Navarro Ortiz
 */

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public ClienteRespuestaDTO registrarCliente(ClienteRegistroDTO dto) {
        // 1. Validar duplicados
        if (clienteRepository.existsById(dto.getNif())) {
            throw new RuntimeException("El cliente con NIF " + dto.getNif() + " ya existe.");
        }

        // 2. Mapeo DTO -> Entidad Cliente
        Cliente cliente = new Cliente();
        cliente.setNifCif(dto.getNif());
        cliente.setNombreCompleto(dto.getNombreCompleto());
        cliente.setEmail(dto.getEmail());

        // 3. Mapeo DTO -> Entidad DatosFiscales
        DatosFiscales df = new DatosFiscales();
        df.setDireccionFiscal(dto.getDireccionFiscal());
        df.setTelefono(dto.getTelefono());
        
        // 4. Gestión Bidireccional
        cliente.setDatosFiscales(df);
        df.setCliente(cliente); // IMPORTANTE: vincular la vuelta para que @MapsId funcione

        // 5. Guardar (CascadeType.ALL guardará los datos fiscales automáticamente)
        Cliente guardado = clienteRepository.save(cliente);

        return new ClienteRespuestaDTO(guardado.getNifCif(), guardado.getNombreCompleto(), guardado.getEmail());
    }

    @Transactional(readOnly = true)
    public List<ClienteRespuestaDTO> listarClientes() {
        return clienteRepository.findAll().stream()
                .map(c -> new ClienteRespuestaDTO(c.getNifCif(), c.getNombreCompleto(), c.getEmail()))
                .collect(Collectors.toList());
    }
}
