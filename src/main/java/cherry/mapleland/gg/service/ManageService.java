package cherry.mapleland.gg.service;

import cherry.mapleland.gg.dto.ManageAuthorityDTO;
import cherry.mapleland.gg.dto.ManageUserDTO;
import cherry.mapleland.gg.entity.MapleUserAuthority;
import cherry.mapleland.gg.entity.MapleUserInfo;
import cherry.mapleland.gg.mapper.ManageGradeMapper;
import cherry.mapleland.gg.repository.MapleUserAuthorityRep;
import cherry.mapleland.gg.repository.MapleUserInfoRep;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ManageService {

    private final ManageGradeMapper manageGradeMapper;

    private final MapleUserInfoRep mapleUserInfoRep;
    private final MapleUserAuthorityRep mapleUserAuthorityRep;

    public List<MapleUserInfo> manageUsers() {
        return manageGradeMapper.manageUserList();
    }

    public List<MapleUserAuthority> manageGradeAuth() {
        String[] gradeNumbers = {"02", "03", "04"};
        List<MapleUserAuthority> manageGrades = new ArrayList<>();

        for(String gradeNumber : gradeNumbers) {
            MapleUserAuthority manageGrade = mapleUserAuthorityRep.findById(gradeNumber).orElseThrow(() -> new RuntimeException("UserGradeCd not found"));
            manageGrades.add(manageGrade);
        }

        return manageGrades;
    }

    public void updateManageUsers(List<ManageUserDTO> updateUsers) {

        for(ManageUserDTO updateUser : updateUsers) {
            MapleUserInfo findUpdateUser = mapleUserInfoRep.findById(updateUser.getId()).orElseThrow(() -> new RuntimeException("userId not found"));
            MapleUserAuthority findUpdateAuthority = mapleUserAuthorityRep.findById(updateUser.getValue()).orElseThrow(() -> new RuntimeException("UserGradeCd not found"));

            findUpdateUser.setUserGradeCd(findUpdateAuthority);
            findUpdateUser.setModifyDt(LocalDateTime.now());
            mapleUserInfoRep.save(findUpdateUser);
        }
    }

    public void updateAuthorities(List<ManageAuthorityDTO> updateGrades) {

        for(ManageAuthorityDTO updateGrade : updateGrades) {
            MapleUserAuthority findGradeInfo = mapleUserAuthorityRep.findById(updateGrade.getGradeCd()).orElseThrow(() -> new RuntimeException("gradeCd not found"));
            findGradeInfo.setSellYn(updateGrade.getSellAuth());
            findGradeInfo.setBuyYn(updateGrade.getBuyAuth());
            findGradeInfo.setCommentYn(updateGrade.getCommentAuth());
            findGradeInfo.setModifyDt(LocalDateTime.now());

            mapleUserAuthorityRep.save(findGradeInfo);
        }
    }
}
