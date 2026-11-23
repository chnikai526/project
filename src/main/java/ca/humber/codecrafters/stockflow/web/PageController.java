package ca.humber.codecrafters.stockflow.web;
import ca.humber.codecrafters.stockflow.repository.*;
import ca.humber.codecrafters.stockflow.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Comparator;
@Controller
public class PageController {
 private final ProductService products;private final InventoryRepository inventory;private final WarehouseRepository warehouses;
 public PageController(ProductService products,InventoryRepository inventory,WarehouseRepository warehouses){this.products=products;this.inventory=inventory;this.warehouses=warehouses;}
 @GetMapping("/") public String home(Model model){
  model.addAttribute("activePage","home");model.addAttribute("productCount",products.count());
  model.addAttribute("warehouseCount",warehouses.count());model.addAttribute("totalUnits",inventory.totalUnits());
  model.addAttribute("lowStockCount",inventory.lowStockCount());
  model.addAttribute("lowStock",inventory.findAllWithDetails().stream().filter(i->i.getQuantityInStock()<=i.getReorderLevel()).limit(5).toList());
  return "index";
 }
 @GetMapping("/about") public String about(Model model){model.addAttribute("activePage","about");return "about";}
 @GetMapping("/warehouses") public String warehouses(Model model){model.addAttribute("activePage","warehouses");model.addAttribute("warehouses",warehouses.findAll().stream().sorted(Comparator.comparing(w->w.getName())).toList());model.addAttribute("stockRows",inventory.findAllWithDetails());return "warehouses";}
}
