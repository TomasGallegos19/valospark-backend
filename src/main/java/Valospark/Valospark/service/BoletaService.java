package Valospark.Valospark.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Valospark.Valospark.model.Boleta;
import Valospark.Valospark.model.DetalleBoleta;
import Valospark.Valospark.repository.BoletaRepository;

@Service
public class BoletaService {

    @Autowired
    private BoletaRepository boletaRepository;

    public List<Boleta> obtenerTodas() {
        return boletaRepository.findAll();
    }

    public Boleta buscarPorId(Integer id) {
        return boletaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Boleta con ID " + id + " no encontrada."));
    }

    public Boleta guardar(Boleta boleta) {
        if (boleta.getFecha() == null) {
            boleta.setFecha(LocalDateTime.now());
        }
        if (boleta.getDetalles() != null) {
            for (DetalleBoleta d : boleta.getDetalles()) {
                d.setBoleta(boleta);
            }
        }
        return boletaRepository.save(boleta);
    }

    public String eliminar(Integer id) {
        buscarPorId(id);
        boletaRepository.deleteById(id);
        return "Boleta con ID " + id + " eliminada.";
    }
}
