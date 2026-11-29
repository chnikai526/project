package ca.humber.codecrafters.stockflow.service;
import ca.humber.codecrafters.stockflow.model.Product;
import ca.humber.codecrafters.stockflow.repository.*;
import ca.humber.codecrafters.stockflow.web.ProductForm;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;
@Service
public class ProductService {
 private final ProductRepository products;
 private final CategoryRepository categories;
 private final BrandRepository brands;
 private final SupplierRepository suppliers;
 public ProductService(ProductRepository products,CategoryRepository categories,BrandRepository brands,SupplierRepository suppliers){
  this.products=products;this.categories=categories;this.brands=brands;this.suppliers=suppliers;
 }
 @Transactional(readOnly=true)
 public Page<Product> search(String q,Long categoryId,Long brandId,int page,int size,String sort,String direction){
  String property=switch(sort){case "name"->"name";case "price"->"price";case "createdAt"->"createdAt";default->"name";};
  Sort.Order order="desc".equalsIgnoreCase(direction)?Sort.Order.desc(property):Sort.Order.asc(property);
  Pageable pageable=PageRequest.of(Math.max(0,page),Math.min(Math.max(size,1),30),Sort.by(order,Sort.Order.asc("id")));
  Specification<Product> filter=(root,query,cb)->cb.conjunction();
  if(q!=null&&!q.isBlank()){
   String term="%"+q.trim().toLowerCase(Locale.ROOT)+"%";
   filter=filter.and((root,query,cb)->cb.or(cb.like(cb.lower(root.get("name")),term),cb.like(cb.lower(root.get("sku")),term)));
  }
  if(categoryId!=null) filter=filter.and((root,query,cb)->cb.equal(root.get("category").get("id"),categoryId));
  if(brandId!=null) filter=filter.and((root,query,cb)->cb.equal(root.get("brand").get("id"),brandId));
  return products.findAll(filter,pageable);
 }
 @Transactional
 public Product create(ProductForm form){
  Product p=new Product();p.setName(form.getName().trim());p.setSku(form.getSku().trim().toUpperCase(Locale.ROOT));
  p.setDescription(form.getDescription()==null?null:form.getDescription().trim());p.setPrice(form.getPrice());
  p.setCategory(categories.findById(form.getCategoryId()).orElseThrow());
  p.setBrand(brands.findById(form.getBrandId()).orElseThrow());
  p.setSupplier(suppliers.findById(form.getSupplierId()).orElseThrow());
  return products.save(p);
 }
 @Transactional public Product update(Long id,ProductForm form){
  Product p=get(id);p.setName(form.getName().trim());p.setSku(form.getSku().trim().toUpperCase(Locale.ROOT));
  p.setDescription(form.getDescription()==null?null:form.getDescription().trim());p.setPrice(form.getPrice());
  p.setCategory(categories.findById(form.getCategoryId()).orElseThrow());
  p.setBrand(brands.findById(form.getBrandId()).orElseThrow());
  p.setSupplier(suppliers.findById(form.getSupplierId()).orElseThrow());return products.save(p);
 }
 @Transactional public void delete(Long id,InventoryRepository inventory){
  Product p=get(id);inventory.deleteAll(inventory.findByProductIdOrderByWarehouseNameAsc(id));inventory.flush();products.delete(p);
 }
 public Product get(Long id){return products.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND,"Product not found"));}
 public long count(){return products.count();}
}
