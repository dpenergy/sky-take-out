package entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "管理员实体类")
public class Admi {
    @Schema(description = "员工id")
    private Integer id;
    @Schema(description = "用户名")
    private String username;
    @Schema(description = "密码")
    private String password;
    @Schema(description = "昵称")
    private String name;
    @Schema(description = "生日")
    private LocalDate birthday;
    @Schema(description = "账号状态")
    private Integer status;
    @Schema(description = "电话号码")
    private String phoneNumber;
    @Schema(description = "入职日期")
    private LocalDate entryDate;
    @Schema(description = "更新日期")
    private LocalDateTime updateTime;
}
