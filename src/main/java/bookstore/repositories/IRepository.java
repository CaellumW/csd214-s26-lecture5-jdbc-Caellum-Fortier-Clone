package bookstore.repositories;


import java.util.List;


public interface IRepository<T> {
    T save(T entity);
    List<T> findAll();
    void delete(Long id);
    long count();
    int deleteAll();
    void close();
    // Add to bookstore.repositories.IRepository.java
    T findByProductId(String productId);
}



