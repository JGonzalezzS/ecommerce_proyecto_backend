package myeshop.backend.service;

import myeshop.backend.dto.*;
import myeshop.backend.model.*;
import myeshop.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Capa de servicio encargada de la lógica de negocio para el procesamiento de pedidos.
 * Gestiona las transacciones, la validación de stock de artículos y la 
 * comunicación entre los repositorios de Clientes, Artículos y Compras con sus DTOs.
 * * @author Juan Ramón González Sobero
 */

@Service
public class CompraService {

    @Autowired
    private CompraRepository compraRepository;
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private ArticuloRepository articuloRepository;

    @Transactional
    public CompraRespuestaDTO procesarCompra(CompraRegistroDTO dto) {
        // 1. Recuperar Cliente
        Cliente cliente = clienteRepository.findById(dto.getClienteNif())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado: " + dto.getClienteNif()));

        // 2. Crear Cabecera de Compra
        Compra compra = new Compra();
        compra.setCliente(cliente);
        compra.setDireccionEnvio(dto.getDireccionEnvio());
        compra.setEstado(EstadoCompra.PENDIENTE);

        // 3. Procesar Líneas (Artículos)
        for (LineaCompraDTO lineaDto : dto.getLineas()) {
            Articulo articulo = articuloRepository.findById(lineaDto.getArticuloId())
                    .orElseThrow(() -> new RuntimeException("Artículo no existe ID: " + lineaDto.getArticuloId()));

            // Validación de Stock
            if (articulo.getStock() < lineaDto.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + articulo.getNombre());
            }

            // Restar Stock
            articulo.setStock(articulo.getStock() - lineaDto.getCantidad());
            articuloRepository.save(articulo); // Actualizamos stock en BD

            // Crear relación y congelar precio (el constructor de ArticuloCompra lo hace)
            ArticuloCompra item = new ArticuloCompra(compra, articulo, lineaDto.getCantidad());
            compra.addArticulo(item);
        }

        // 4. Guardar Todo (Cascade)
        Compra compraGuardada = compraRepository.save(compra);

        return convertirADTO(compraGuardada);
    }
    
    // Método auxiliar para transformar Entidad -> DTO Respuesta
    private CompraRespuestaDTO convertirADTO(Compra compra) {
        List<LineaCompraDTO> lineasDto = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (ArticuloCompra ac : compra.getArticulos()) {
            BigDecimal subtotal = ac.getPrecioUnitarioCongelado().multiply(new BigDecimal(ac.getCantidad()));
            total = total.add(subtotal);

            lineasDto.add(new LineaCompraDTO(
                ac.getArticulo().getId(),
                ac.getArticulo().getNombre(),
                ac.getCantidad(),
                ac.getPrecioUnitarioCongelado()
            ));
        }

        return new CompraRespuestaDTO(
            compra.getId(),
            compra.getFechaCompra(),
            compra.getEstado().toString(),
            compra.getDireccionEnvio(),
            total,
            lineasDto
        );
    }
}
