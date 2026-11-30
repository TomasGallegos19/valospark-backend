package Valospark.Valospark.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Valospark.Valospark.model.Categoria;
import Valospark.Valospark.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> obtenerTodas() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria con ID " + id + " no encontrada."));
    }

    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Categoria actualizar(Integer id, Categoria datos) {
        Categoria c = buscarPorId(id);
        c.setNombre(datos.getNombre());
        return categoriaRepository.save(c);
    }

    public String eliminar(Integer id) {
        buscarPorId(id);
        categoriaRepository.deleteById(id);
        return "Categoria con ID " + id + " eliminada.";
    }
}