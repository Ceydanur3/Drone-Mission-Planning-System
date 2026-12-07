import java.time.LocalDateTime;
public class Mission {

    private String missionType;
    private int distance;
    private String weather;
    private String threatLevel;
    private String missionId;
    private LocalDateTime createdDate;
    
    public Mission(String missionType, int distance,
                   String weather, String threatLevel) {

        this.missionType = missionType;
        this.distance = distance;
        this.weather = weather;
        this.threatLevel = threatLevel;
        this.missionId = "M-" + System.currentTimeMillis();
        this.createdDate = LocalDateTime.now();
    }

    public String getMissionType() {
        return missionType;
    }

    public int getDistance() {
        return distance;
    }

    public String getWeather() {
        return weather;
    }

    public String getThreatLevel() {
        return threatLevel;
    }
    public String getMissionId() {
        return missionId;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
}