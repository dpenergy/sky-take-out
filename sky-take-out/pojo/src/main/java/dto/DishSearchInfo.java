package dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DishSearchInfo {
    private String name;
    private Double startPrice;
    private Double endPrice;
    private Integer currentPage;
    private Integer pageSize;
    private Integer start;
}
