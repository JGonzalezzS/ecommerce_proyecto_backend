package myeshop.backend.controller;

import myeshop.backend.dto.ArticuloDTO;
import myeshop.backend.service.ArticuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * Controlador para la gestión de artículos en el sistema.
 * Actúa como intermediario entre la capa de servicio y la interfaz de usuario.
 * * @author Juan Ramón González Sobero
 */

@Controller
public class ArticuloController {

    @Autowired
    private ArticuloService articuloService;

    public ArticuloDTO crearArticulo(ArticuloDTO dto) {
        System.out.println("--- [CONTROLLER] Creando artículo: " + dto.getNombre() + " ---");
        try {
            ArticuloDTO resultado = articuloService.crearArticulo(dto);
            System.out.println("--- [CONTROLLER] Artículo creado con ID: " + resultado.getId() + " ---");
            return resultado;
        } catch (Exception e) {
            System.err.println("--- [CONTROLLER] Error al crear artículo: " + e.getMessage());
            return null;
        }
    }

    public List<ArticuloDTO> obtenerCatalogo() {
        System.out.println("--- [CONTROLLER] Listando catálogo completo ---");
        return articuloService.listarCatalogo();
    }
}
