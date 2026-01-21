package myeshop.backend.controller;

import myeshop.backend.dto.ClienteRegistroDTO;
import myeshop.backend.dto.ClienteRespuestaDTO;
import myeshop.backend.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * Controlador encargado de gestionar las peticiones relacionadas con los clientes.
 * Permite el registro de nuevos usuarios y la consulta del listado general.
 * * @author Alejandro Navarro Ortiz
 */

@Controller
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    public ClienteRespuestaDTO registrar(ClienteRegistroDTO peticion) {
        System.out.println("--- [CONTROLLER] Iniciando registro de cliente: " + peticion.getNif() + " ---");
        try {
            ClienteRespuestaDTO respuesta = clienteService.registrarCliente(peticion);
            System.out.println("--- [CONTROLLER] Cliente registrado con éxito ---");
            return respuesta;
        } catch (Exception e) {
            System.err.println("--- [CONTROLLER] Error al registrar: " + e.getMessage());
            return null; // En una app real, lanzaríamos una excepción controlada
        }
    }

    public List<ClienteRespuestaDTO> listarClientes() {
        System.out.println("--- [CONTROLLER] Solicitando lista de clientes ---");
        return clienteService.listarClientes();
    }
}
