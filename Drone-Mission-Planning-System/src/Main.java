import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MissionStatistics statistics =
                new MissionStatistics();
        DroneManager manager =
                new DroneManager();

        manager.addDrone(
                new Drone(
                        "Bayraktar TB2",
                        300,
                        85,
                        220,
                        8000));

        manager.addDrone(
                new Drone(
                        "ANKA",
                        250,
                        90,
                        200,
                        9000));

        manager.addDrone(
                new Drone(
                        "AKSUNGUR",
                        750,
                        95,
                        250,
                        12000));

        MissionHistory history =
                new MissionHistory();

        RiskAnalyzer analyzer =
                new RiskAnalyzer();

        ReportGenerator generator =
                new ReportGenerator();

        while (true) {

            System.out.println("\n===== MENU =====");

            System.out.println(
                    "1- Yeni Gorev");

            System.out.println(
                    "2- Gorev Gecmisi");

            System.out.println(
                    "3- İstatikler");
            System.out.println(
            		"4- Cıkıs");

            int choice =
                    scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print(
                            "Gorev Turu: ");

                    String missionType =
                            scanner.nextLine();

                    System.out.print(
                            "Mesafe(km): ");

                    int distance =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Hava Durumu: ");

                    String weather =
                            scanner.nextLine();

                    System.out.print(
                            "Tehdit Seviyesi: ");

                    String threat =
                            scanner.nextLine();

                    Mission mission =
                            new Mission(
                                    missionType,
                                    distance,
                                    weather,
                                    threat);

                    int risk =
                            analyzer.calculateRisk(
                                    mission);

                    Drone bestDrone =
                            manager.findBestDrone(
                                    mission);

                    if (bestDrone == null) {

                        System.out.println(
                                "Uygun drone bulunamadi.");

                        break;
                    }

                    String report =
                            generator
                                    .generateReport(
                                            bestDrone,
                                            mission,
                                            risk);

                    System.out.println(report);

                    history.addReport(report);
                    statistics.increaseMissionCount();
                    break;

                case 2:

                    history.showHistory();

                    break;

                case 3:

                    System.out.println(
                            "\n===== ISTATISTIKLER =====");

                    System.out.println(
                            "Toplam Gorev: "
                            + statistics.getTotalMission());

                    break;
                    
                case 4:

                    System.out.println(
                            "Program sonlandirildi.");

                    scanner.close();

                    return;

                default:

                    System.out.println(
                            "Gecersiz secim.");
            }
        }
    }
}