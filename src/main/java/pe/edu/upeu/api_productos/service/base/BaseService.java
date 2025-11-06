package pe.edu.upeu.api_productos.service.base;

import java.util.List;

public interface BaseService<T> {
    List<T> findAll();
    T findById(Long id);
    T save(T entity);
    T update(Long id, T entity);
    void delete(Long id);
}
