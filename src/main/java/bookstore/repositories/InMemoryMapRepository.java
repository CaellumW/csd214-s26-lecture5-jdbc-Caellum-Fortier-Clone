package bookstore.repositories;

import bookstore.entities.ProductEntity;

import java.util.List;

public class InMemoryMapRepository implements IRepository<ProductEntity> {
    private Long idCounter = 1L;

    @Override
    public ProductEntity save(ProductEntity entity) {
        return null;
    }

    @Override
    public ProductEntity findById(Long id) {
        return null;
    }

    @Override
    public ProductEntity findByProductId(String productId) {
        return null;
    }

    @Override
    public List<ProductEntity> findAll() {
        return List.of();
    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public int deleteAll() {
        return 0;
    }

    @Override
    public String getDataSourceType() {
        return "VOLATILE RAM (HashMap - Indexed Search)";
    }

    @Override
    public void close() {

    }
}
