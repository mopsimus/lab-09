package by.edu.lab;
import java.util.*;
public interface ProductRepository {
 List<Product> findAll(); Optional<Product> findById(long id); Product insert(ProductRequest r);
 boolean update(long id,ProductRequest r); boolean delete(long id); boolean changeStock(long id,int delta);
}