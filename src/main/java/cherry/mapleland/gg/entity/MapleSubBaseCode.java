package cherry.mapleland.gg.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "MAPLE_SUB_BASECODE")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapleSubBaseCode {

    @Id
    @Column(name = "SUB_BASE_CD", nullable = false, length = 20)
    private String subBaseCd;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BASE_CD", nullable = false)
    private MapleBaseCode baseCd;

    @Column(name = "SUB_BASE_NAME", nullable = false, length = 70)
    private String subBaseName;

    @Column(name = "USE_YN")
    private int useYn;
}