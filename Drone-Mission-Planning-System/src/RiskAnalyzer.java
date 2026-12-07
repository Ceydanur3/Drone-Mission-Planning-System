public class RiskAnalyzer {

    public int calculateRisk(Mission mission) {

        int risk = 0;

        String missionType =
                mission.getMissionType().toLowerCase();

        String weather =
                mission.getWeather().toLowerCase();

        String threatLevel =
                mission.getThreatLevel().toLowerCase();

        // Hava Durumu Riski
        switch (weather) {

            case "gunesli":
                risk += 0;
                break;

            case "bulutlu":
                risk += 10;
                break;

            case "yagmurlu":
                risk += 20;
                break;

            case "ruzgarli":
                risk += 30;
                break;

            case "firtinali":
                risk += 50;
                break;
        }

        // Tehdit Riski
        switch (threatLevel) {

            case "dusuk":
                risk += 10;
                break;

            case "orta":
                risk += 25;
                break;

            case "yuksek":
                risk += 45;
                break;

            case "kritik":
                risk += 70;
                break;
        }

        // Gorev Riski
        switch (missionType) {

            case "kesif":
                risk += 12;
                break;

            case "gozetleme":
                risk += 18;
                break;

            case "kargo":
                risk += 25;
                break;

            case "aramakurtarma":
                risk += 35;
                break;
        }

        return risk;
    }
}