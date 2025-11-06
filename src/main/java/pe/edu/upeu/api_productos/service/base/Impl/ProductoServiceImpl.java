package pe.edu.upeu.api_productos.service.base.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.upeu.api_productos.entity.Producto;
import pe.edu.upeu.api_productos.repository.ProductoRepository;
import pe.edu.upeu.api_productos.service.base.BaseService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements BaseService<Producto> {

    private final ProductoRepository repository;

    @Override
    public List<Producto> findAll() {
        return repository.findAll();
    }

    @Override
    public Producto findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Producto save(Producto entity) {
        return repository.save(entity);
    }

    @Override
    public Producto update(Long id, Producto entity) {
        Producto existing = findById(id);
        existing.setNombre(entity.getNombre());
        existing.setPrecio(entity.getPrecio());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
