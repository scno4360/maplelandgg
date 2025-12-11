package cherry.mapleland.gg.repository;

import cherry.mapleland.gg.entity.MapleTrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MapleTradeRep extends JpaRepository<MapleTrade, Long> {

}
