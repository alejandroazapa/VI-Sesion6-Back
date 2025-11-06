package pe.edu.upeu.api_productos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.api_productos.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
