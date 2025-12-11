package cherry.mapleland.gg.mapper;

import cherry.mapleland.gg.vo.CommentSelectVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ItemCommentMapper {
    List<CommentSelectVo> ItemCommentList(@Param("tradeNo") String tradeNo);
}
