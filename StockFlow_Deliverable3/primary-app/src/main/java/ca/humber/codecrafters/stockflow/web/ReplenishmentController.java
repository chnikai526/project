package ca.humber.codecrafters.stockflow.web;
import ca.humber.codecrafters.stockflow.repository.InventoryRepository;
import ca.humber.codecrafters.stockflow.service.ReplenishmentClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller @RequestMapping("/replenishments")
public class ReplenishmentController {
 private final ReplenishmentClient client; private final InventoryRepository inventory;
 public ReplenishmentController(ReplenishmentClient client,InventoryRepository inventory){this.client=client;this.inventory=inventory;}
 @GetMapping public String dashboard(Model model){model.addAttribute("activePage","replenishments");model.addAttribute("stock",inventory.findAllWithDetails());try{model.addAttribute("requests",client.list());model.addAttribute("summary",client.summary());model.addAttribute("online",true);}catch(RestClientException e){model.addAttribute("online",false);}return "replenishments";}
 @PostMapping public String create(@RequestParam Long inventoryId,RedirectAttributes flash){var row=inventory.findById(inventoryId);if(row.isEmpty()){flash.addFlashAttribute("warning","Inventory record not found.");return "redirect:/replenishments";}var r=row.get();try{client.create(new ReplenishmentClient.Input(r.getProduct().getSku(),r.getWarehouse().getName(),r.getQuantityInStock(),r.getReorderLevel()));flash.addFlashAttribute("success","Replenishment request sent.");}catch(RestClientException e){flash.addFlashAttribute("warning","Service unavailable or request failed. Check the dashboard before retrying.");}return "redirect:/replenishments";}
 @PostMapping("/{id}/complete") public String complete(@PathVariable Long id,RedirectAttributes flash){try{client.complete(id);flash.addFlashAttribute("success","Request completed.");}catch(RestClientException e){flash.addFlashAttribute("warning","Could not complete request.");}return "redirect:/replenishments";}
 @PostMapping("/{id}/delete") public String delete(@PathVariable Long id,RedirectAttributes flash){try{client.delete(id);flash.addFlashAttribute("success","Request deleted.");}catch(RestClientException e){flash.addFlashAttribute("warning","Could not delete request.");}return "redirect:/replenishments";}
}
