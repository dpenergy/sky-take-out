package entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "套餐实体类")
public class Setmeal {
    @Schema(description = "套餐id")
    private Integer id;
    @Schema(description = "套餐名称")
    private String name;
    @Schema(description = "套餐状态")
    private Integer status;
    @Schema(description = "套餐价格")
    private Double price;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
