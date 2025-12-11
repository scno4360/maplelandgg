package cherry.mapleland.gg.repository;

import cherry.mapleland.gg.entity.MapleComment;
import cherry.mapleland.gg.entity.MapleTrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MapleCommentRep extends JpaRepository<MapleComment, Long> {
    @Query("SELECT m FROM MapleComment m WHERE m.tradeNo = :tradeNo")
    List<MapleComment> findComments(@Param("tradeNo") MapleTrade tradeNo);
}
