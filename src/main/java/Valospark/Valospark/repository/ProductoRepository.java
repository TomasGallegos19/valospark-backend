package Valospark.Valospark.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Valospark.Valospark.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}