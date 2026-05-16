package com.example.Orderservice.dto;

import com.example.Orderservice.enums.OrderStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderResponseDTO {
     private Long orderID;
     private OrderStatus status;
}
