package cherry.mapleland.gg.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@NoArgsConstructor
@Getter
@Setter
public class UserSessionDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String userId;
    private String userEmail;
    private String nickname;
    private String userGradeCd;
    private Long sellCnt;
    private Long buyCnt;
    private int sellYn;
    private int buyYn;
    private int commentYn;
}
