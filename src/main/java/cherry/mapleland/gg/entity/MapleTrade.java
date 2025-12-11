package cherry.mapleland.gg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "MAPLE_TRADE")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapleTrade {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "trade_seq")
    @SequenceGenerator(
            name = "trade_seq",
            sequenceName = "MAPLE_TRADESEQ",
            allocationSize = 1
    )
    @Column(name = "TRADE_NO", nullable = false)
    private Long tradeNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID", nullable = false)
    private MapleUserInfo userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EQUIP_NO", nullable = false)
    private MapleEquipment equipNo;

    @Column(name = "TRADE_CD", length = 20)
    private String tradeCd;

    @Column(name = "PRICE")
    private Long price;

    @Column(name = "ATTACK_POW")
    private Long attackPow;

    @Column(name = "SPELL_POW")
    private Long spellPow;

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

    @Column(name = "UPGRADE_SUCCESS")
    private Long upgradeSuccess;

    @Column(name = "UPGRADE_CNT")
    private Long upgradeCnt;

    @Column(name = "BARGAIN_YN")
    private int bargainYn;

    @Column(name = "ITEM_COMMENT", length = 500)
    private String itemComment;

    @Column(name = "CREATE_DT", nullable = false)
    private LocalDateTime createDt;

    @Column(name = "MODIFY_DT", nullable = false)
    private LocalDateTime modifyDt;

    @Column(name = "PHYSICAL_DEFENSE", nullable = false)
    private Long physicalDefense;

    @Column(name = "MAGIC_DEFENSE", nullable = false)
    private Long magicDefense;

    @Column(name = "TRADE_YN", nullable = false)
    private int tradeYn;
}
