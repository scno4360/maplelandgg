package cherry.mapleland.gg.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ManageAuthorityDTO {
    private String gradeCd;
    private int sellAuth;
    private int buyAuth;
    private int commentAuth;
}
