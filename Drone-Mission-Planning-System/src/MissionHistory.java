import java.util.ArrayList;

public class MissionHistory {

    private ArrayList<String> missionReports;

    public MissionHistory() {
        missionReports = new ArrayList<>();
    }

    public void addReport(String report) {
        missionReports.add(report);
    }

    public void showHistory() {

        if (missionReports.isEmpty()) {
            System.out.println("Kayitli gorev bulunamadi.");
            return;
        }

        System.out.println("\n===== GOREV GECMISI =====");

        for (int i = 0; i < missionReports.size(); i++) {

            System.out.println("\nGorev " + (i + 1));

            System.out.println(missionReports.get(i));
        }
    }
}
