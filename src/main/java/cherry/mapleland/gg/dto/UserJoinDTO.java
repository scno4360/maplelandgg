package cherry.mapleland.gg.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserJoinDTO {
    private String id;          // 사용자 ID
    private String email;       // 사용자 이메일
    private String password;    // 사용자 비밀번호
    private String nickname;    // 사용자 닉네임
}
