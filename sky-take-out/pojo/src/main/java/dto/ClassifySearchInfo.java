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
    private String name;
    private String type;
    private Integer currentPage;
    private Integer pageSize;
    private Integer start;
}
