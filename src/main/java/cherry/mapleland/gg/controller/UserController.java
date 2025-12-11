package cherry.mapleland.gg.controller;

import cherry.mapleland.gg.dto.*;
import cherry.mapleland.gg.entity.MapleSubBaseCode;
import cherry.mapleland.gg.entity.MapleUserAuthority;
import cherry.mapleland.gg.entity.MapleUserInfo;
import cherry.mapleland.gg.service.ManageService;
import cherry.mapleland.gg.service.SubBaseCdService;
import cherry.mapleland.gg.service.UserConnectService;
import cherry.mapleland.gg.util.Pair;
import cherry.mapleland.gg.util.Triple;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
@RestController
@RequiredArgsConstructor
@RequestMapping("user")
public class UserController {

    private final UserConnectService userConnectService;
    private final AuthenticationManager authenticationManager;
    private final ManageService manageService;
    private final SubBaseCdService subBaseCdService;

    @GetMapping("/idCheck")
    public Pair<Boolean, String> isDuplicateId(@RequestParam(value="id") String id) {
        boolean isDuplicate = userConnectService.duplicateChk(id);

        return new Pair<>(isDuplicate, isDuplicate ? "중복된 ID입니다." : "사용 가능한 ID입니다.");
    }

    @GetMapping("/emailCheck")
    public Pair<Boolean, String> isDuplicateEmail(@RequestParam(value="email") String email) {
        boolean isDuplicate = userConnectService.duplicateEmail(email);

        return new Pair<>(isDuplicate, isDuplicate ? "중복된 이메일입니다." : "사용 가능한 이메일입니다.");
    }

    @PostMapping("/joinId")
    public ResponseEntity<?> joinUser(@RequestBody UserJoinDTO request) {
        try {
            userConnectService.registerUser(request.getId(), request.getEmail(), request.getPassword(), request.getNickname());
            return ResponseEntity.ok("회원가입 성공");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("회원가입 실패: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDTO loginRequest, HttpSession session) {
        try {
            // Spring Security를 통한 인증 처리
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUserId(),
                            loginRequest.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 로그인 성공 후 사용자 정보 가져오기
            UserSessionDTO dto = userConnectService.userLogin(loginRequest.getUserId(), loginRequest.getPassword());

            if (dto != null) {

                session.setAttribute("user", dto);
                return ResponseEntity.ok("로그인 성공");
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("유저 정보 없음");
            }

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("아이디 또는 비밀번호가 틀렸습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("로그인 실패: " + e.getMessage());
        }
    }

    @GetMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok("로그아웃 성공");
    }

    @GetMapping("/session")
    public ResponseEntity<?> getUser(HttpSession session) {
        UserSessionDTO userSessionDto = (UserSessionDTO) session.getAttribute("user");

        if(userSessionDto != null) {

            Triple<MapleUserInfo, MapleUserAuthority, Boolean> updateSessionChk = userConnectService.userUpdateChk(userSessionDto);

            if (Objects.equals(updateSessionChk.getThird(), true)) {

                MapleUserInfo updateUserInfo = updateSessionChk.getFirst();
                MapleUserAuthority updateUserAuthorityInfo = updateSessionChk.getSecond();

                userSessionDto.setUserGradeCd(updateUserAuthorityInfo.getUserGradeCd());
                userSessionDto.setSellCnt(updateUserInfo.getSellCnt());
                userSessionDto.setBuyCnt(updateUserInfo.getBuyCnt());
                userSessionDto.setSellYn(updateUserAuthorityInfo.getSellYn());
                userSessionDto.setBuyYn(updateUserAuthorityInfo.getBuyYn());
                userSessionDto.setCommentYn(updateUserAuthorityInfo.getCommentYn());

                session.setAttribute("user", userSessionDto);
            }
        }

        assert userSessionDto != null;
        return ResponseEntity.ok(userSessionDto);
    }

    @PostMapping("/manageUsers")
    public List<MapleUserInfo> manageUser() {
        return manageService.manageUsers();
    }

    @PostMapping("/updateUserGrade")
    public void updateUserGrade(@RequestBody List<ManageUserDTO> modifyGrades) {
        manageService.updateManageUsers(modifyGrades);
    }

    @PostMapping("/gradeType")
    public List<MapleSubBaseCode> gradeTypes() {
        return subBaseCdService.userAuthorCd();
    }

    @PostMapping("/authType")
    public List<MapleUserAuthority> gradeAuthorities() {
        return manageService.manageGradeAuth();
    }

    @PostMapping("/updateAuthority")
    public void updateGradeAuthorities(@RequestBody List<ManageAuthorityDTO> modifyAuthGrades) {
        manageService.updateAuthorities(modifyAuthGrades);
    }
}
