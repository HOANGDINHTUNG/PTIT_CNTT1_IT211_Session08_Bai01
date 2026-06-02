package com.re.bai01.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequest {

    @NotBlank(message = "SKU không được đẻ trống")
    private String sku;

    @NotNull(message = "Số lượng không được đẻ trống")
    @Min(value = 1, message = "Số lương nhập xuất kho phải lớn hơn 1")
    private Integer quantity;
}
