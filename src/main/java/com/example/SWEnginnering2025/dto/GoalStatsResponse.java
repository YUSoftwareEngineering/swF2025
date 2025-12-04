package com.example.SWEnginnering2025.dto;

import java.util.List;

public class GoalStatsResponse {

    // 프론트에서 total_completed, recent_completed 로 읽고 있으므로 이름을 그대로 맞춘다
    private long total_completed;
    private List<RecentGoalInfo> recent_completed;

    public GoalStatsResponse(long total_completed, List<RecentGoalInfo> recent_completed) {
        this.total_completed = total_completed;
        this.recent_completed = recent_completed;
    }

    public long getTotal_completed() {
        return total_completed;
    }

    public List<RecentGoalInfo> getRecent_completed() {
        return recent_completed;
    }
}
