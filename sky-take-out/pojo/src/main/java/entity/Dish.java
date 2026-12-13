package entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "菜品实体类")
public class Dish {
    @Schema(description = "菜品id")
    private Integer id;
    @Schema(description = "菜品名称")
    private String name;
    @Schema(description = "菜品状态")
    private Integer status;
    @Schema(description = "菜品价格")
    private Double price;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
