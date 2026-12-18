package by.edu.lab;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
@RestController @RequestMapping("/api/products") public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service){this.service=service;}
 @GetMapping public List<ProductResponse> all(){return service.list().stream().map(ProductResponse::from).toList();}
 @GetMapping("/{id}") public ProductResponse get(@PathVariable long id){return ProductResponse.from(service.get(id));}
 @PostMapping public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request){ProductResponse p=ProductResponse.from(service.create(request));return ResponseEntity.created(URI.create("/api/products/"+p.id())).body(p);}
 @PutMapping("/{id}") public ProductResponse update(@PathVariable long id,@Valid @RequestBody ProductRequest request){return ProductResponse.from(service.update(id,request));}
 @PatchMapping("/{id}/stock") public ProductResponse stock(@PathVariable long id,@Valid @RequestBody StockRequest request){return ProductResponse.from(service.changeStock(id,request.delta()));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable long id){service.delete(id);return ResponseEntity.noContent().build();}
}