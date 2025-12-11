package cherry.mapleland.gg.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "MAPLE_BASECODE")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapleBaseCode {

    @Id
    @Column(name = "BASE_CD", nullable = false, length = 20)
    private String baseCd;

    @Column(name = "BASE_NAME", nullable = false, length = 70)
    private String baseName;

    @Column(name = "USE_YN")
    private int useYn; // 기본값 1
}
