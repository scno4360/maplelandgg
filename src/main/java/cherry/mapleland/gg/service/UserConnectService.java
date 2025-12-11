package cherry.mapleland.gg.service;

import cherry.mapleland.gg.dto.UserSessionDTO;
import cherry.mapleland.gg.entity.MapleUserAuthority;
import cherry.mapleland.gg.entity.MapleUserInfo;
import cherry.mapleland.gg.mapper.UserConnectMapper;

import cherry.mapleland.gg.repository.MapleUserAuthorityRep;
import cherry.mapleland.gg.repository.MapleUserInfoRep;
import cherry.mapleland.gg.util.HashUtil;
import cherry.mapleland.gg.util.Triple;
import lombok.*;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserConnectService implements UserDetailsService {

    private final UserConnectMapper userConnectMapper;

    private final MapleUserAuthorityRep mapleUserAuthorityRep;
    private final MapleUserInfoRep mapleUserInfoRep;

    /**
     *  Spring Security 인증용 메서드
     */
    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        MapleUserInfo mapleUserInfo = mapleUserInfoRep.findByUserId(userId)
                .orElseThrow(() -> new UsernameNotFoundException("해당 사용자를 찾을 수 없습니다."));

        return User.builder()
                .username(mapleUserInfo.getUserId())
                .password(mapleUserInfo.getPassword()) // 해시된 비밀번호
                .roles("USER") // 필요시 user.getUserGradeCd().getCodeName() 등으로 동적으로 지정 가능
                .build();
    }

    public boolean duplicateChk(String userId) {
        int duplicateValue = userConnectMapper.idDuplicate(userId);
        return duplicateValue == 1;
    }

    public boolean duplicateEmail(String userEmail) {
        int duplicateValue = userConnectMapper.emailDuplicate(userEmail);
        return duplicateValue == 1;
    }

    public void registerUser(String userId, String email, String password, String nickname) {

        // 아이디 중복 체크 예시
        if (mapleUserInfoRep.existsByUserId(userId)) {
            throw new RuntimeException("이미 존재하는 아이디입니다.");
        }

        // 이메일 중복 체크 예시
        if (mapleUserInfoRep.existsByEmail(userId)) {
            throw new RuntimeException("이미 존재하는 이메일입니다.");
        }

        // 비밀번호 해시 처리
        String hashedPassword = HashUtil.sha256(password);
        MapleUserAuthority mapleUserAuthority = mapleUserAuthorityRep.findById("04").orElseThrow(() -> new RuntimeException("userGradeCd not found"));

        // 사용자 저장
        MapleUserInfo user = MapleUserInfo.builder()
                .userId(userId)
                .email(email)
                .password(hashedPassword)
                .nickname(nickname)
                .userGradeCd(mapleUserAuthority)
                .sellCnt(15L)
                .buyCnt(15L)
                .createDt(LocalDateTime.now())
                .modifyDt(LocalDateTime.now())
                .build();

        mapleUserInfoRep.save(user);
    }

    public Triple<MapleUserInfo, MapleUserAuthority, Boolean> userUpdateChk(UserSessionDTO userSessionDTO) {
        MapleUserInfo updateUserData = mapleUserInfoRep.findByUserId(userSessionDTO.getUserId()).orElseThrow(() -> new RuntimeException("userId not found"));
        MapleUserAuthority updateUserAuth = mapleUserAuthorityRep.findById(userSessionDTO.getUserGradeCd()).orElseThrow(() -> new RuntimeException("userGradeCd not found"));

        boolean updated = !Objects.equals(userSessionDTO.getUserGradeCd(), updateUserAuth.getUserGradeCd());
        if(!Objects.equals(userSessionDTO.getSellCnt(), updateUserData.getSellCnt())) updated = true;
        if(!Objects.equals(userSessionDTO.getBuyCnt(), updateUserData.getBuyCnt())) updated = true;
        if(!Objects.equals(userSessionDTO.getSellYn(), updateUserAuth.getSellYn())) updated = true;
        if(!Objects.equals(userSessionDTO.getBuyYn(), updateUserAuth.getBuyYn())) updated = true;
        if(!Objects.equals(userSessionDTO.getCommentYn(), updateUserAuth.getCommentYn())) updated = true;

        return new Triple<>(updateUserData, updateUserAuth, updated);
    }

    public UserSessionDTO userLogin(String username, String password) {
        Optional<MapleUserInfo> userOpt = mapleUserInfoRep.findByUserId(username);
        if (userOpt.isPresent()) {
            MapleUserInfo mapleUserInfo = userOpt.get();
            if (HashUtil.sha256(password).equals(mapleUserInfo.getPassword())) {

                UserSessionDTO userSessionDTO = new UserSessionDTO();
                userSessionDTO.setUserId(mapleUserInfo.getUserId());
                userSessionDTO.setUserEmail(mapleUserInfo.getEmail());
                userSessionDTO.setNickname(mapleUserInfo.getNickname());
                userSessionDTO.setSellCnt(mapleUserInfo.getSellCnt());
                userSessionDTO.setBuyCnt(mapleUserInfo.getBuyCnt());

                if (mapleUserInfo.getUserGradeCd() != null) {
                    userSessionDTO.setUserGradeCd(mapleUserInfo.getUserGradeCd().getUserGradeCd());
                    userSessionDTO.setSellYn(mapleUserInfo.getUserGradeCd().getSellYn());
                    userSessionDTO.setBuyYn(mapleUserInfo.getUserGradeCd().getBuyYn());
                    userSessionDTO.setCommentYn(mapleUserInfo.getUserGradeCd().getCommentYn());
                }

                return userSessionDTO;
            }
        }

        return null; // 인증 실패
    }
}
