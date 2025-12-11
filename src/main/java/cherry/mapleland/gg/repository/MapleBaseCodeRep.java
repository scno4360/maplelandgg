package cherry.mapleland.gg.repository;

import cherry.mapleland.gg.entity.MapleBaseCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MapleBaseCodeRep extends JpaRepository<MapleBaseCode, String> {
    // findById는 JpaRepository에서 기본으로 제공하는 메서드입니다.
}
