package ca.humber.codecrafters.stockflow.web;
import ca.humber.codecrafters.stockflow.repository.*;
import ca.humber.codecrafters.stockflow.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/products")
public class ProductController {
 private final ProductService products;private final ProductRepository productRepository;
 private final CategoryRepository categories;private final BrandRepository brands;private final SupplierRepository suppliers;private final InventoryRepository inventory;
 public ProductController(ProductService products,ProductRepository productRepository,CategoryRepository categories,BrandRepository brands,SupplierRepository suppliers,InventoryRepository inventory){
  this.products=products;this.productRepository=productRepository;this.categories=categories;this.brands=brands;this.suppliers=suppliers;this.inventory=inventory;
 }
 @ModelAttribute("categories") public Object categories(){return categories.findAll();}
 @ModelAttribute("brands") public Object brands(){return brands.findAll();}
 @ModelAttribute("suppliers") public Object suppliers(){return suppliers.findAll();}
 @GetMapping public String list(@RequestParam(defaultValue="") String q,@RequestParam(required=false) Long categoryId,@RequestParam(required=false) Long brandId,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="8") int size,@RequestParam(defaultValue="name") String sort,@RequestParam(defaultValue="asc") String direction,Model model){
  Page<?> result=products.search(q,categoryId,brandId,page,size,sort,direction);
  model.addAttribute("products",result);model.addAttribute("q",q);model.addAttribute("categoryId",categoryId);model.addAttribute("brandId",brandId);
  model.addAttribute("sort",sort);model.addAttribute("direction",direction);model.addAttribute("size",size);
  model.addAttribute("activePage","products");return "products/list";
 }
 @GetMapping("/new") public String newForm(Model model){model.addAttribute("productForm",new ProductForm());model.addAttribute("activePage","products");return "products/new";}
 @PostMapping public String create(@Valid @ModelAttribute("productForm") ProductForm form,BindingResult errors,Model model,RedirectAttributes flash){
  if(form.getSku()!=null&&productRepository.existsBySkuIgnoreCase(form.getSku().trim())) errors.rejectValue("sku","duplicate","This SKU already exists. Enter a unique SKU.");
  if(form.getCategoryId()!=null&&!categories.existsById(form.getCategoryId())) errors.rejectValue("categoryId","invalid","Choose a category from the list.");
  if(form.getBrandId()!=null&&!brands.existsById(form.getBrandId())) errors.rejectValue("brandId","invalid","Choose a brand from the list.");
  if(form.getSupplierId()!=null&&!suppliers.existsById(form.getSupplierId())) errors.rejectValue("supplierId","invalid","Choose a supplier from the list.");
  if(errors.hasErrors()){model.addAttribute("activePage","products");return "products/new";}
  try {var saved=products.create(form);flash.addFlashAttribute("success","Product saved successfully and added to the database.");return "redirect:/products/"+saved.getId();}
  catch(DataIntegrityViolationException ex){errors.rejectValue("sku","duplicate","This SKU already exists. Enter a unique SKU.");model.addAttribute("activePage","products");return "products/new";}
 }
 @GetMapping("/{id}") public String detail(@PathVariable Long id,Model model){
  model.addAttribute("product",products.get(id));model.addAttribute("stock",inventory.findByProductIdOrderByWarehouseNameAsc(id));model.addAttribute("activePage","products");return "products/detail";
 }
}
