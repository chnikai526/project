package ca.humber.codecrafters.stockflow.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.Duration;
@Service public class ReplenishmentClient {
 private final RestTemplate http; private final String endpoint;
 public ReplenishmentClient(RestTemplateBuilder builder,@Value("${stockflow.replenishment-url}") String base){http=builder.connectTimeout(Duration.ofSeconds(2)).readTimeout(Duration.ofSeconds(3)).build();endpoint=base+"/api/replenishments";}
 public record Input(String sku,String warehouse,int quantity,int reorderLevel){}
 public record Row(Long id,String sku,String warehouse,int quantity,int reorderLevel,boolean completed,int shortage,int recommendedUnits){}
 public record Summary(long total,long open,long completed,long shortageUnits,long recommendedUnits){}
 public Row[] list(){return http.getForObject(endpoint,Row[].class);}
 public Summary summary(){return http.getForObject(endpoint+"/summary",Summary.class);}
 public void create(Input input){http.postForObject(endpoint,input,Row.class);}
 public void complete(Long id){http.put(endpoint+"/{id}/complete",null,id);}
 public void delete(Long id){http.delete(endpoint+"/{id}",id);}
}
