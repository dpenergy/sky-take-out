package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "分类管理的查询条件")
public class ClassifySearchInfo {
    @Schema(description = "匹配分类名称")
    private String name;
    @Schema(description = "分类类型")
    private String type;
    @Schema(description = "当前页码")
    private Integer currentPage;
    @Schema(description = "单页数据条数")
    private Integer pageSize;
    @Schema(description = "起始索引")
    private Integer start;
}
