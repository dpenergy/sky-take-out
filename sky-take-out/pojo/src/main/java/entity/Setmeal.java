package entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Setmeal {
    private Integer id;
    private String name;
    private Integer status;
    private Double price;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
