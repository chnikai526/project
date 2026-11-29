package ca.humber.codecrafters.stockflow.web;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public class ProductForm {
 @NotBlank(message="Product name is required.") @Size(min=2,max=120,message="Name must be between 2 and 120 characters.") private String name;
 @NotBlank(message="SKU is required.") @Pattern(regexp="[A-Za-z0-9][A-Za-z0-9_-]{2,39}",message="SKU must be 3–40 characters: letters, numbers, hyphens or underscores.") private String sku;
 @Size(max=500,message="Description must be 500 characters or fewer.") private String description;
 @NotNull(message="Price is required.") @DecimalMin(value="0.00",message="Price cannot be negative.") @DecimalMax(value="999999.99",message="Price is too high.") @Digits(integer=6,fraction=2,message="Use a price with up to 2 decimal places.") private BigDecimal price;
 @NotNull(message="Select a category.") private Long categoryId;
 @NotNull(message="Select a brand.") private Long brandId;
 @NotNull(message="Select a supplier.") private Long supplierId;
 public String getName(){return name;} public void setName(String x){name=x;}
 public String getSku(){return sku;} public void setSku(String x){sku=x;}
 public String getDescription(){return description;} public void setDescription(String x){description=x;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal x){price=x;}
 public Long getCategoryId(){return categoryId;} public void setCategoryId(Long x){categoryId=x;}
 public Long getBrandId(){return brandId;} public void setBrandId(Long x){brandId=x;}
 public Long getSupplierId(){return supplierId;} public void setSupplierId(Long x){supplierId=x;}
}
