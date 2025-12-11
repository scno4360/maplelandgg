package cherry.mapleland.gg.repository;

import cherry.mapleland.gg.entity.MapleEquipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MapleEquipmentRep extends JpaRepository<MapleEquipment, Long> {
    // findById는 JpaRepository에서 기본으로 제공하는 메서드입니다.
}
