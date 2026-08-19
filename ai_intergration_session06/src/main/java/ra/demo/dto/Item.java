package ra.demo.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Item {
    private Long id;
    private String name;
    private Integer quantity;
    private Double price;
}
