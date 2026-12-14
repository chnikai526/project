package ca.humber.codecrafters.stockflow.web;
import ca.humber.codecrafters.stockflow.repository.*;
import ca.humber.codecrafters.stockflow.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/admin")
public class AdminController {
 private final ProductService service;private final ProductRepository products;private final InventoryRepository inventory;
 private final CategoryRepository categories;private final BrandRepository brands;private final SupplierRepository suppliers;private final AppUserRepository users;
 public AdminController(ProductService service,ProductRepository products,InventoryRepository inventory,CategoryRepository categories,BrandRepository brands,SupplierRepository suppliers,AppUserRepository users){
  this.service=service;this.products=products;this.inventory=inventory;this.categories=categories;this.brands=brands;this.suppliers=suppliers;this.users=users;
 }
 @ModelAttribute("categories") Object categories(){return categories.findAll();}
 @ModelAttribute("brands") Object brands(){return brands.findAll();}
 @ModelAttribute("suppliers") Object suppliers(){return suppliers.findAll();}
 @GetMapping public String dashboard(Model model){model.addAttribute("items",products.findAll(org.springframework.data.domain.Sort.by("name")));model.addAttribute("userCount",users.count());model.addAttribute("activePage","admin");return "admin/index";}
 @GetMapping("/products/{id}/edit") public String edit(@PathVariable Long id,Model model){
  var item=service.get(id);ProductForm form=new ProductForm();form.setName(item.getName());form.setSku(item.getSku());form.setDescription(item.getDescription());form.setPrice(item.getPrice());form.setCategoryId(item.getCategory().getId());form.setBrandId(item.getBrand().getId());form.setSupplierId(item.getSupplier().getId());
  model.addAttribute("productForm",form);model.addAttribute("productId",id);model.addAttribute("activePage","admin");return "admin/edit";
 }
 @PostMapping("/products/{id}/edit") public String save(@PathVariable Long id,@Valid @ModelAttribute("productForm") ProductForm form,BindingResult errors,Model model,RedirectAttributes flash){
  service.get(id);
  if(form.getSku()!=null&&products.existsBySkuIgnoreCaseAndIdNot(form.getSku().trim(),id))errors.rejectValue("sku","duplicate","This SKU is already used by another product.");
  if(form.getCategoryId()!=null&&!categories.existsById(form.getCategoryId()))errors.rejectValue("categoryId","invalid","Choose an existing category.");
  if(form.getBrandId()!=null&&!brands.existsById(form.getBrandId()))errors.rejectValue("brandId","invalid","Choose an existing brand.");
  if(form.getSupplierId()!=null&&!suppliers.existsById(form.getSupplierId()))errors.rejectValue("supplierId","invalid","Choose an existing supplier.");
  if(errors.hasErrors()){model.addAttribute("productId",id);model.addAttribute("activePage","admin");return "admin/edit";}
  try{service.update(id,form);}catch(DataIntegrityViolationException ex){errors.rejectValue("sku","duplicate","This SKU is already used by another product.");model.addAttribute("productId",id);return "admin/edit";}
  flash.addFlashAttribute("success","Product updated successfully.");return "redirect:/admin";
 }
 @PostMapping("/products/{id}/delete") public String delete(@PathVariable Long id,RedirectAttributes flash){
  service.delete(id,inventory);flash.addFlashAttribute("success","Product deleted. Related inventory rows were removed.");return "redirect:/admin";
 }
}
