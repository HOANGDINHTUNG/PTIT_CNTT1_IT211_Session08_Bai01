package com.re.bai01.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class InventoryInspectResponse {

    private Integer totalQuantity;

    private Double totalInventoryValue;
}
