package Valospark.Valospark.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Valospark.Valospark.model.Boleta;

@Repository
public interface BoletaRepository extends JpaRepository<Boleta, Integer> {
}
