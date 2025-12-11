package cherry.mapleland.gg.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ItemTradeOptionDTO {

    private String equipsNo;
    private String priceMin;
    private String priceMax;
    private String upgradeSuccessCntMin;
    private String upgradeSuccessCntMax;
    private String atkMin;
    private String atkMax;
    private String spellMin;
    private String spellMax;
    private String strMin;
    private String strMax;
    private String dexMin;
    private String dexMax;
    private String intMin;
    private String intMax;
    private String lukMin;
    private String lukMax;
    private String physicalDefMin;
    private String physicalDefMax;
    private String magicalDefMin;
    private String magicalDefMax;
    private String accuracyMin;
    private String accuracyMax;
    private String evasionRateMin;
    private String evasionRateMax;
    private String movementSpeedMin;
    private String movementSpeedMax;
    private String jumpMin;
    private String jumpMax;
    private String upgradeCntMin;
    private String upgradeCntMax;
    private int itemAllShowYn;
    private String orderBy;
    private String equipTypeIndex;
}
