package cherry.mapleland.gg.mapper;

import cherry.mapleland.gg.vo.ItemStatVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ItemTradeMapper {

    List<ItemStatVo> tradeItemList(
                                        @Param("sellBuyCd") String sellBuyCd,
                                        @Param("equipNumbers") long[] equipNumbers,
                                        @Param("priceRange") long[] priceRange,
                                        @Param("atkRange") int[] atkRange,
                                        @Param("spellRange") int[] spellRange,
                                        @Param("strRange") int[] strRange,
                                        @Param("dexRange") int[] dexRange,
                                        @Param("intRange") int[] intRange,
                                        @Param("lukRange") int[] lukRange,
                                        @Param("accuracyRange") int[] accuracyRange,
                                        @Param("evasionRange") int[] evasionRange,
                                        @Param("speedRange") int[] speedRange,
                                        @Param("jumpRange") int[] jumpRange,
                                        @Param("phyDefRange") int[] phyDefRange,
                                        @Param("magicDefRange") int[] magicDefRange,
                                        @Param("upgradeRange") int[] upgradeRange,
                                        @Param("upgradeCntRange") int[] upgradeCntRange,
                                        @Param("equipTradeYn") int equipTradeYn,
                                        @Param("orderType") String orderType,
                                        @Param("searchEquipType") String searchEquipType
                                    );
}
