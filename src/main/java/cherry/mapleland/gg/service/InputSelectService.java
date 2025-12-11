package cherry.mapleland.gg.service;

import cherry.mapleland.gg.entity.MapleEquipment;
import cherry.mapleland.gg.mapper.ItemInputMapper;
import cherry.mapleland.gg.util.Pair;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InputSelectService {

    private final ItemInputMapper itemInputMapper;

    public Pair<Integer, List<MapleEquipment>> inputSearch(String equipType, String words, int page) {

        List<MapleEquipment> selectData = itemInputMapper.itemInputList(equipType, words);
        int dataCnt = selectData.size();
        int maxPage;

        if(dataCnt == 0) maxPage = 1;
        else maxPage = dataCnt % 20 == 0 ? dataCnt / 20 : (dataCnt / 20) + 1;

        int startIndex = (page - 1) * 20;
        int slices = dataCnt % 20 == 0 ? 20 : (page == maxPage ? dataCnt % 20 : 20);

        List<MapleEquipment> sliceData;

        if(dataCnt == 0) {
            sliceData = new ArrayList<>();
        } else if(page <= maxPage) {
            sliceData = selectData.subList(startIndex, startIndex + slices);
        } else {
            sliceData = new ArrayList<>();
        }

        return new Pair<>(maxPage, sliceData);
    }

    public List<MapleEquipment> tradeAddItemSearch(String type, String word) {
        return itemInputMapper.itemInputList(type, word);
    }
}
