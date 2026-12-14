package ca.humber.codecrafters.replenishment;
import jakarta.validation.constraints.*;
public record RequestInput(@NotBlank @Size(max=40) String sku,@NotBlank @Size(max=100) String warehouse,@NotNull @Min(0) @Max(1000000) Integer quantity,@NotNull @Min(1) @Max(1000000) Integer reorderLevel) {}
