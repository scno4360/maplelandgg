package cherry.mapleland.gg.vo;

import cherry.mapleland.gg.entity.MapleTrade;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ItemStatVo extends MapleTrade {

    private String upgradeEquipName;
    private String attackPowOpt;
    private String spellPowOpt;
    private String strOpt;
    private String dexOpt;
    private String intOpt;
    private String lukOpt;
    private String physicalDefOpt;
    private String magicDefOpt;
    private String accuracyOpt;
    private String evasionRateOpt;
    private String movementSpeedOpt;
    private String jumpOpt;
    private String timesAgo;
    private String userGradeCd;
    private String userGradeName;
    private long userSellCnt;
    private long userBuyCnt;
}
