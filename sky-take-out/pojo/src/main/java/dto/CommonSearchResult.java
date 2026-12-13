package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "分页查询结果，通用实体类")
public class CommonSearchResult<T> {
    @Schema(description = "当前页查询到的数据表")
    private List<T> resultList;
    @Schema(description = "数据总条数")
    private Integer total;
}