package cherry.mapleland.gg.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class SearchRequestDTO {

    private String equipType;
    private String context;
    private int page;
}
