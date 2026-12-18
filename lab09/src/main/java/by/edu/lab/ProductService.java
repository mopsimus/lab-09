package by.edu.lab;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service @Transactional public class ProductService {
 private final ProductRepository products;
 public ProductService(ProductRepository products){this.products=products;}
 public List<Product> list(){return products.findAll();}
 public Product get(long id){return products.findById(id).orElseThrow(()->new NotFoundException("Товар не найден: "+id));}
 public Product create(ProductRequest r){try{return products.insert(r);}catch(DataIntegrityViolationException e){throw new ConflictException("SKU уже используется");}}
 public Product update(long id,ProductRequest r){try{if(!products.update(id,r))throw new NotFoundException("Товар не найден: "+id);return get(id);}catch(DataIntegrityViolationException e){throw new ConflictException("SKU уже используется");}}
 public Product changeStock(long id,int delta){get(id);if(delta==0 || !products.changeStock(id,delta))throw new ConflictException("Недопустимое изменение остатка");return get(id);}
 public void delete(long id){try{if(!products.delete(id))throw new NotFoundException("Товар не найден: "+id);}catch(DataIntegrityViolationException e){throw new ConflictException("Товар используется в заказе");}}
}