package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "菜品管理的查询条件")
public class DishSearchInfo {
    @Schema(description = "匹配菜品名称")
    private String name;
    @Schema(description = "起始价格")
    private Double startPrice;
    @Schema(description = "结束价格")
    private Double endPrice;
    @Schema(description = "当前页码")
    private Integer currentPage;
    @Schema(description = "单页数据条数")
    private Integer pageSize;
    @Schema(description = "起始索引")
    private Integer start;
}
