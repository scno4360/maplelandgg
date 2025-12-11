package cherry.mapleland.gg.mapper;

import cherry.mapleland.gg.entity.MapleEquipment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ItemInputMapper {
    List<MapleEquipment> itemInputList(@Param("equipTypeCd") String equipTypeCd, @Param("equipContext") String equipContext);
}
