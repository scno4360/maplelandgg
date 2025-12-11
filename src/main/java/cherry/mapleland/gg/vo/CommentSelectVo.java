package cherry.mapleland.gg.vo;

import cherry.mapleland.gg.entity.MapleComment;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CommentSelectVo extends MapleComment {

    private String nickname;
    private String userGradeCd;
    private String createDay;
    private String createTime;
}
