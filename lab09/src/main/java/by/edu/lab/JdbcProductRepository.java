package by.edu.lab;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;
import java.sql.Statement;
import java.util.*;
@Repository public class JdbcProductRepository implements ProductRepository {
 private final JdbcTemplate jdbc;
 public JdbcProductRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 private Product map(java.sql.ResultSet rs,int n) throws java.sql.SQLException {return new Product(rs.getLong("id"),rs.getString("sku"),rs.getString("name"),rs.getBigDecimal("price"),rs.getInt("quantity"));}
 public List<Product> findAll(){return jdbc.query("SELECT * FROM products ORDER BY id",this::map);}
 public Optional<Product> findById(long id){return jdbc.query("SELECT * FROM products WHERE id=?",this::map,id).stream().findFirst();}
 public Product insert(ProductRequest r){var keys=new GeneratedKeyHolder();jdbc.update(c->{var p=c.prepareStatement("INSERT INTO products(sku,name,price,quantity) VALUES(?,?,?,?)",Statement.RETURN_GENERATED_KEYS);p.setString(1,r.sku());p.setString(2,r.name());p.setBigDecimal(3,r.price());p.setInt(4,r.quantity());return p;},keys);Number key=Objects.requireNonNull(keys.getKey());return findById(key.longValue()).orElseThrow();}
 public boolean update(long id,ProductRequest r){return jdbc.update("UPDATE products SET sku=?,name=?,price=?,quantity=? WHERE id=?",r.sku(),r.name(),r.price(),r.quantity(),id)==1;}
 public boolean delete(long id){return jdbc.update("DELETE FROM products WHERE id=?",id)==1;}
 public boolean changeStock(long id,int delta){return jdbc.update("UPDATE products SET quantity=quantity+? WHERE id=? AND CAST(quantity AS BIGINT)+? BETWEEN 0 AND 1000000",delta,id,delta)==1;}
}