package cherry.mapleland.gg.repository;

import cherry.mapleland.gg.entity.MapleBaseCode;
import cherry.mapleland.gg.entity.MapleSubBaseCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MapleSubBaseCodeRep extends JpaRepository<MapleSubBaseCode, String> {

    @Query("SELECT m FROM MapleSubBaseCode m WHERE m.baseCd = :baseCd")
    List<MapleSubBaseCode> findByBaseCd(@Param("baseCd") MapleBaseCode baseCd);
}
