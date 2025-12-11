package cherry.mapleland.gg.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "MAPLE_USER_AUTHORITY")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapleUserAuthority {

    @Id
    @Column(name = "USER_GRADE_CD", nullable = false, length = 20)
    private String userGradeCd;

    @Column(name = "SELL_YN")
    private int sellYn;

    @Column(name = "BUY_YN")
    private int buyYn;

    @Column(name = "COMMENT_YN")
    private int commentYn;

    @Column(name = "MODIFY_DT", nullable = false)
    private LocalDateTime modifyDt;
}
