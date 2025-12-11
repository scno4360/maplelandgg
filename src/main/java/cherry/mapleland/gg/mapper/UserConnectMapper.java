package cherry.mapleland.gg.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserConnectMapper {

    int idDuplicate(@Param("id") String id);

    int emailDuplicate(@Param("email") String email);
}
