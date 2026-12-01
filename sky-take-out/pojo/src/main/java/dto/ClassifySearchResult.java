package dto;

import entity.Classify;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClassifySearchResult {
    private Integer total;
    private List<Classify>  classifyList;
}
