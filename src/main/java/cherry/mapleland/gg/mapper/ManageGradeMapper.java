package cherry.mapleland.gg.mapper;

import cherry.mapleland.gg.entity.MapleUserInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ManageGradeMapper {
    List<MapleUserInfo> manageUserList();
}
