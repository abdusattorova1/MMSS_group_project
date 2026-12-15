package uz.pdp.service.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.exception.ResourceNotFoundException;
import uz.pdp.edutrack.service.CrudService;

import java.util.List;

public abstract class AbstractCrudService<T> implements CrudService<T> {

    protected final JpaRepository<T, Long> repository;

    protected AbstractCrudService(JpaRepository<T, Long> repository) {
        this.repository = repository;
    }

    @Override
    public T create(T entity) {
        return repository.save(entity);
    }

    @Override
    public T getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Resource not found: " + id));
    }

    @Override
    public List<T> getAll() {
        return repository.findAll();
    }

    @Override
    public T update(Long id, T entity) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Resource not found: " + id);
        }

        try {
            var field = entity.getClass().getDeclaredField("id");
            field.setAccessible(true);
            field.set(entity, id);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Entity must have an id field", e);
        }

        return repository.save(entity);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Resource not found: " + id);
        }

        repository.deleteById(id);
    }
}
