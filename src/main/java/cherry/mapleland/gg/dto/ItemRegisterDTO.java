package cherry.mapleland.gg.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ItemRegisterDTO {

    private String userId;
    private String tradeCd;
    private Long equipNo;
    private Long str;
    private Long dex;
    private Long intelligence;
    private Long luk;
    private Long hp;
    private Long mp;
    private Long attackPow;
    private Long spellPow;
    private Long physicalDefense;
    private Long magicDefense;
    private Long accuracy;
    private Long evasionRate;
    private Long movementSpeed;
    private Long jump;
    private Long upgradeSuccess;
    private Long upgradeCnt;
    private Long price;
    private int bargainYn;
    private String comment;
}
