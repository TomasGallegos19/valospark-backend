package Valospark.Valospark.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Valospark.Valospark.model.Producto;
import Valospark.Valospark.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    //Producto se cambia
    
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Integer id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con ID " + id + " no encontrado."));
    }

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto actualizar(Integer id, Producto datos) {
        Producto p = buscarPorId(id);
        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setImagen(datos.getImagen());
        p.setCategoriaId(datos.getCategoriaId());
        return productoRepository.save(p);
    }

    public Producto actualizarParcial(Integer id, Producto datos) {
        Producto p = buscarPorId(id);
        if (datos.getNombre() != null) p.setNombre(datos.getNombre());
        if (datos.getPrecio() != null) p.setPrecio(datos.getPrecio());
        if (datos.getImagen() != null) p.setImagen(datos.getImagen());
        if (datos.getCategoriaId() != null) p.setCategoriaId(datos.getCategoriaId());
        return productoRepository.save(p);
    }

    public String eliminar(Integer id) {
        buscarPorId(id);
        productoRepository.deleteById(id);
        return "Producto con ID " + id + " eliminado.";
    }
}