package ca.humber.codecrafters.stockflow.model;
import jakarta.persistence.*;
@Entity @Table(name="brands")
public class Brand {
 @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="brand_seq") @SequenceGenerator(name="brand_seq",sequenceName="brand_sequence",initialValue=1000,allocationSize=1) private Long id;
 @Column(name="brand_name",nullable=false,unique=true,length=80) private String name;
 @Column(name="country_of_origin",length=80) private String countryOfOrigin;
 public Long getId(){return id;} public String getName(){return name;} public String getCountryOfOrigin(){return countryOfOrigin;}
}
