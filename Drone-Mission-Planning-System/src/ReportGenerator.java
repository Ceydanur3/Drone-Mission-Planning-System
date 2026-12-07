import java.io.FileWriter;
import java.io.IOException;
public class ReportGenerator {

    public String generateReport(
            Drone drone,
            Mission mission,
            int riskScore) {

        String riskLevel;

        if (riskScore <= 30) {
            riskLevel = "Dusuk";
        } else if (riskScore <= 60) {
            riskLevel = "Orta";
        } else if (riskScore <= 90) {
            riskLevel = "Yuksek";
        } else {
            riskLevel = "Kritik";
        }

        int successRate =
                Math.max(0, 100 - riskScore);

        String report =
                "\n===== GOREV RAPORU =====\n" +
                "Drone: " + drone.getModel() + "\n" +
                "Gorev: " + mission.getMissionType() + "\n" +
                "Mission ID: " +
                mission.getMissionId() + "\n" +
                "Tarih: " +
                mission.getCreatedDate() + "\n" +
                "Mesafe: " + mission.getDistance() + " km\n" +
                "Hava Durumu: " + mission.getWeather() + "\n" +
                "Tehdit Seviyesi: " + mission.getThreatLevel() + "\n" +
                "Risk Skoru: " + riskScore + "\n" +
                "Risk Seviyesi: " + riskLevel + "\n" +
                "Basari Ihtimali: %" + successRate + "\n";

        if (riskScore > 70) {
            report += "SONUC: Gorev Onerilmiyor\n";
        } else {
            report += "SONUC: Gorev Uygulanabilir\n";
        }

        report += "========================";

        return report;
    }
    public void saveReportToFile(String report) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "mission_reports.txt",
                            true);

            writer.write(report);
            writer.write("\n\n");

            writer.close();

            System.out.println(
                    "Rapor dosyaya kaydedildi.");

        } catch (IOException e) {

            System.out.println(
                    "Dosya kaydetme hatasi!");
        }
    }
}