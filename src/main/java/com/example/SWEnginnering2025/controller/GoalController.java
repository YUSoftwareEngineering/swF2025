/*Project: AttachmentController.java
        Author: 이채민, 한지윤
        Date of creation: 2025.11.22
        Date of last update: 2025.11.24
                */

package com.example.SWEnginnering2025.controller;

import com.example.SWEnginnering2025.dto.*;
import com.example.SWEnginnering2025.model.AchievementColor;
import com.example.SWEnginnering2025.service.GoalService;
import com.example.SWEnginnering2025.util.JwtTokenProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;


@RestController // "나는 컨트롤러야, JSON으로 대답할게"
@RequestMapping("/api/v1/goals") // "주소는 이걸로 시작해"

public class GoalController {

    private final GoalService goalService;
    private final JwtTokenProvider jwtTokenProvider;   // 🔹 추가

    public GoalController(GoalService goalService, JwtTokenProvider jwtTokenProvider) {
        this.goalService = goalService;
        this.jwtTokenProvider = jwtTokenProvider; // [추가]
    }

    // 1. 목표 생성 (POST)
    @PostMapping
    public ResponseEntity<GoalResponse> createGoal(@RequestBody @Valid CreateGoalRequest request) { // @Valid 추가
        GoalResponse response = goalService.createGoal(request);
        return ResponseEntity.ok(response);
    }

    // 2. 목표 수정 (PUT /api/v1/goals/{id})
    @PutMapping("/{id}")
    public ResponseEntity<GoalResponse> updateGoal(@PathVariable Long id, @RequestBody @Valid CreateGoalRequest request) { // @Valid 추가
        GoalResponse response = goalService.updateGoal(id, request);
        return ResponseEntity.ok(response);
    }

    // 3. 목표 삭제 (DELETE /api/v1/goals/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable Long id) {
        goalService.deleteGoal(id);
        return ResponseEntity.ok().build();
    }

    // 4. 목표 상태 변경 (PATCH)
    @PatchMapping("/{id}/status")
    public ResponseEntity<GoalResponse> updateStatus(
            @PathVariable Long id,
            @RequestBody GoalStatusRequest request) {

        GoalResponse response = goalService.updateStatus(id, request);
        return ResponseEntity.ok(response);
    }

    // 5. 목표 일괄 상태 변경 (PATCH)
    @PatchMapping("/status/bulk")
    public ResponseEntity<Void> updateStatusBulk(@RequestBody GoalBulkUpdateRequest request) {
        goalService.updateStatusBulk(request);
        return ResponseEntity.ok().build();
    }
    //6. 목표 실패 처리
    @PostMapping("/{id}/fail")
    public ResponseEntity<Void> markGoalAsFailed(@PathVariable Long id) {
        goalService.markGoalAsFailed(id);
        return ResponseEntity.ok().build();
    }

    // 7. 날짜별 성과 색상 조회 (GET /api/v1/goals/achievement?date=2025-11-25)
    @GetMapping("/achievement")
    public ResponseEntity<AchievementColor> getAchievementColor(@RequestParam LocalDate date) {
        AchievementColor color = goalService.getAchievementColor(date);
        return ResponseEntity.ok(color);
    }

    // [추가] 프로필 페이지 - 내 목표 통계
    @GetMapping("/stats")
    public ResponseEntity<GoalStatsResponse> getGoalStats(
            @RequestHeader("Authorization") String authHeader
    ) {
        // "Bearer xxx.yyy.zzz" 에서 토큰만 분리
        String token = authHeader.replace("Bearer ", "").trim();
        Long userId = jwtTokenProvider.getUserIdFromToken(token);

        GoalStatsResponse stats = goalService.getGoalStats(userId);
        return ResponseEntity.ok(stats);
    }
}