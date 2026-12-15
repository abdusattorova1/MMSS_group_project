package uz.pdp.service;

import java.util.List;

public interface CrudService<T> {

    T create(T entity);

    T getById(Long id);

    List<T> getAll();

    T update(Long id, T entity);

    void delete(Long id);
}
