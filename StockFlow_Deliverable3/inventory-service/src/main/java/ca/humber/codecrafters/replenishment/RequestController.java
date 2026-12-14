package ca.humber.codecrafters.replenishment;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/replenishments")
public class RequestController {
 private final RequestRepository repo;
 public RequestController(RequestRepository repo){this.repo=repo;}
 @GetMapping public List<StockRequest> list(){return repo.findAllByOrderByIdDesc();}
 @GetMapping("/{id}") public StockRequest get(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public StockRequest create(@Valid @RequestBody RequestInput input){return repo.save(new StockRequest(input,false));}
 @PutMapping("/{id}") public StockRequest update(@PathVariable Long id,@Valid @RequestBody RequestInput input){var row=get(id);row.apply(input);return repo.save(row);}
 @PutMapping("/{id}/complete") public StockRequest complete(@PathVariable Long id){var row=get(id);row.setCompleted(true);return repo.save(row);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.delete(get(id));}
 public record Summary(long total,long open,long completed,long shortageUnits,long recommendedUnits){}
 @GetMapping("/summary") public Summary summary(){var rows=repo.findAll();var open=rows.stream().filter(r->!r.isCompleted()).toList();return new Summary(rows.size(),open.size(),rows.size()-open.size(),open.stream().mapToLong(StockRequest::getShortage).sum(),open.stream().mapToLong(StockRequest::getRecommendedUnits).sum());}
}
