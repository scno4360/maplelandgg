package cherry.mapleland.gg.service;

import cherry.mapleland.gg.entity.MapleBaseCode;
import cherry.mapleland.gg.entity.MapleSubBaseCode;
import cherry.mapleland.gg.repository.MapleBaseCodeRep;
import cherry.mapleland.gg.repository.MapleSubBaseCodeRep;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SubBaseCdService {

    private final MapleBaseCodeRep mapleBaseCodeRep;

    private final MapleSubBaseCodeRep mapleSubBaseCodeRep;

    public List<MapleSubBaseCode> equipTypeSubBaseCd() {
        MapleBaseCode map01 = mapleBaseCodeRep.findById("MAP01").orElseThrow(() -> new RuntimeException("BaseCode not found"));
        return mapleSubBaseCodeRep.findByBaseCd(map01);
    }


    public List<MapleSubBaseCode> attackSpeedSubBaseCd() {
        MapleBaseCode map02 = mapleBaseCodeRep.findById("MAP02").orElseThrow(() -> new RuntimeException("BaseCode not found"));
        return mapleSubBaseCodeRep.findByBaseCd(map02);
    }

    public List<MapleSubBaseCode> userAuthorCd() {
        MapleBaseCode map04 = mapleBaseCodeRep.findById("MAP04").orElseThrow(() -> new RuntimeException("BaseCode not found"));
        return mapleSubBaseCodeRep.findByBaseCd(map04);
    }
}
