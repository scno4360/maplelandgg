package cherry.mapleland.gg.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "MAPLE_EQUIPMENT")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapleEquipment {

    @Id
    @Column(name = "EQUIP_NO", nullable = false)
    private Long equipNo;

    @Column(name = "EQUIP_TYPE_CD", nullable = false, length = 20)
    private String equipTypeCd;

    @Column(name = "REQ_LEV")
    private Long reqLev;

    @Column(name = "REQ_STR")
    private Long reqStr;

    @Column(name = "REQ_DEX")
    private Long reqDex;

    @Column(name = "REQ_INT")
    private Long reqInt;

    @Column(name = "REQ_LUK")
    private Long reqLuk;

    @Column(name = "ATTACK_POW")
    private Long attackPow;

    @Column(name = "SPELL_POW")
    private Long spellPow;

    @Column(name = "ATTACK_SPEED_CD", nullable = false, length = 20)
    private String attackSpeedCd;

    @Column(name = "STR")
    private Long str;

    @Column(name = "DEX")
    private Long dex;

    @Column(name = "INT")
    private Long intelligence;

    @Column(name = "LUK")
    private Long luk;

    @Column(name = "ACCURACY")
    private Long accuracy;

    @Column(name = "EVASION_RATE")
    private Long evasionRate;

    @Column(name = "HP")
    private Long hp;

    @Column(name = "MP")
    private Long mp;

    @Column(name = "MOVEMENT_SPEED")
    private Long movementSpeed;

    @Column(name = "JUMP")
    private Long jump;

    @Column(name = "SELL_PRICE")
    private Long sellPrice;

    @Column(name = "UPGRADE_CNT")
    private Long upgradeCnt;

    @Column(name = "IMAGE_PATH", nullable = false, length = 200)
    private String imagePath;

    @Column(name = "EQUIP_NAME", nullable = false, length = 200)
    private String equipName;

    @Column(name = "PHYSICAL_DEFENSE", nullable = false)
    private Long physicalDefense;

    @Column(name = "MAGIC_DEFENSE", nullable = false)
    private Long magicDefense;
}
