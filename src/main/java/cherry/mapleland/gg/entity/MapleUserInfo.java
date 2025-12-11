package cherry.mapleland.gg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "MAPLE_USERINFO")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapleUserInfo {

    @Id
    @Column(name = "USER_ID", length = 70, nullable = false)
    private String userId;

    @Column(name = "EMAIL", length = 200, nullable = false)
    private String email;

    @Column(name = "NICKNAME", length = 70, nullable = false)
    private String nickname;

    @Column(name = "PASSWORD", length = 200, nullable = false)
    private String password;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_GRADE_CD", nullable = false)
    private MapleUserAuthority userGradeCd;

    @Column(name = "SELL_CNT")
    private Long sellCnt;

    @Column(name = "BUY_CNT")
    private Long buyCnt;

    @Column(name = "CREATE_DT", nullable = false)
    private LocalDateTime createDt;

    @Column(name = "MODIFY_DT", nullable = false)
    private LocalDateTime modifyDt;
}
