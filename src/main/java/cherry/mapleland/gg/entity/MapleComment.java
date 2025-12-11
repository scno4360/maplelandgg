package cherry.mapleland.gg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "MAPLE_COMMENT")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MapleComment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comment_seq")
    @SequenceGenerator(
            name = "comment_seq",
            sequenceName = "MAPLE_COMMENTSEQ",
            allocationSize = 1
    )
    @Column(name = "COMMENT_NO", nullable = false)
    private Long commentNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TRADE_NO")
    private MapleTrade tradeNo;

    @Column(name = "USER_ID", length = 70, nullable = false)
    private String userId;

    @Column(name = "TEXT", length = 2000)
    private String text;

    @Column(name = "CREATE_DT", nullable = false)
    private LocalDateTime createDt;

    @Column(name = "MODIFY_DT", nullable = false)
    private LocalDateTime modifyDt;
}
