package cherry.mapleland.gg.repository;

import cherry.mapleland.gg.entity.MapleUserInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MapleUserInfoRep extends JpaRepository<MapleUserInfo, String> {
    boolean existsByUserId(String userId);
    boolean existsByEmail(String email);

    @Query("SELECT m FROM MapleUserInfo m INNER JOIN FETCH m.userGradeCd WHERE m.userId = :userId")
    Optional<MapleUserInfo> findByUserId(@Param("userId") String userId);
}
