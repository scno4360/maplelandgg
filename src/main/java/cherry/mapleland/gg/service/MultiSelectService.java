package cherry.mapleland.gg.service;

import cherry.mapleland.gg.entity.MapleEquipment;
import cherry.mapleland.gg.mapper.MultiSelectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MultiSelectService {

    private final MultiSelectMapper multiSelectMapper;

    public List<MapleEquipment> multiSelectEquips(List<String> params) {
        return multiSelectMapper.multiSelectList(params);
    }
}
