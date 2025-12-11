package cherry.mapleland.gg.repository;

import cherry.mapleland.gg.entity.MapleUserAuthority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MapleUserAuthorityRep extends JpaRepository<MapleUserAuthority, String> {

}
