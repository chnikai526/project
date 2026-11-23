package ca.humber.codecrafters.stockflow.model;
import jakarta.persistence.*;
@Entity @Table(name="suppliers")
public class Supplier {
 @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="supplier_seq") @SequenceGenerator(name="supplier_seq",sequenceName="supplier_sequence",initialValue=1000,allocationSize=1) private Long id;
 @Column(name="supplier_name",nullable=false,length=120) private String name;
 @Column(name="contact_person",length=100) private String contactPerson;
 @Column(name="phone_number",length=30) private String phoneNumber;
 @Column(length=120) private String email;
 @Column(length=250) private String address;
 public Long getId(){return id;} public String getName(){return name;} public String getContactPerson(){return contactPerson;} public String getPhoneNumber(){return phoneNumber;} public String getEmail(){return email;} public String getAddress(){return address;}
}
