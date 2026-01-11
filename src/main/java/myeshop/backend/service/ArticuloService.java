package myeshop.backend.service;

import myeshop.backend.dto.ArticuloDTO;
import myeshop.backend.model.Articulo;
import myeshop.backend.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository articuloRepository;

    @Transactional
    public ArticuloDTO crearArticulo(ArticuloDTO dto) {
        Articulo articulo = new Articulo();
        articulo.setNombre(dto.getNombre());
        articulo.setDescripcion(dto.getDescripcion());
        articulo.setPrecioActual(dto.getPrecio());
        articulo.setStock(dto.getStock());

        Articulo guardado = articuloRepository.save(articulo);
        dto.setId(guardado.getId());
        return dto;
    }

    @Transactional(readOnly = true)
    public List<ArticuloDTO> listarCatalogo() {
        return articuloRepository.findAll().stream()
                .map(a -> new ArticuloDTO(a.getId(), a.getNombre(), a.getDescripcion(), a.getPrecioActual(), a.getStock()))
                .collect(Collectors.toList());
    }
}
