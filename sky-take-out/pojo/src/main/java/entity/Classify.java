package entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "分类实体类")
public class Classify {
    @Schema(description = "分类id")
    private Integer id;
    @Schema(description = "分类名称")
    private String name;
    @Schema(description = "分类类型")
    private Integer type;
    @Schema(description = "分类状态")
    private Integer status;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
