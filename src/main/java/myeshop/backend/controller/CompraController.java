package myeshop.backend.controller;

import myeshop.backend.dto.CompraRegistroDTO;
import myeshop.backend.dto.CompraRespuestaDTO;
import myeshop.backend.service.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

/**
 * Controlador dedicado a la gestión del proceso de compras.
 * Orquestra la recepción de pedidos y devuelve la confirmación del ticket generado.
 * * @author Juan Ramón González Sobero
 */

@Controller
public class CompraController {

    @Autowired
    private CompraService compraService;

    public CompraRespuestaDTO realizarPedido(CompraRegistroDTO pedido) {
        System.out.println("--- [CONTROLLER] Procesando nuevo pedido para cliente: " + pedido.getClienteNif() + " ---");
        try {
            CompraRespuestaDTO resultado = compraService.procesarCompra(pedido);
            System.out.println("--- [CONTROLLER] Pedido procesado OK. Total: " + resultado.getTotalCompra() + " ---");
            return resultado;
        } catch (Exception e) {
            System.err.println("--- [CONTROLLER] Fallo en el pedido: " + e.getMessage());
            e.printStackTrace(); // Útil para ver dónde falló exactamente
            return null;
        }
    }
}
