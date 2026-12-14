package ca.humber.codecrafters.replenishment;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class ReplenishmentApplication {
 public static void main(String[] args){SpringApplication.run(ReplenishmentApplication.class,args);}
 @Bean CommandLineRunner seed(RequestRepository repo){return args->{if(repo.count()==0){repo.save(new StockRequest(new RequestInput("ELEC-CH65","Toronto Distribution Hub",8,12),false));repo.save(new StockRequest(new RequestInput("FIT-ROPE10","Vaughan Fulfilment Site",5,10),false));}};}
}
