import java.util.ArrayList;

public class DroneManager {

    private ArrayList<Drone> drones;

    public DroneManager() {
        drones = new ArrayList<>();
    }

    public void addDrone(Drone drone) {
        drones.add(drone);
    }

    public Drone findBestDrone(Mission mission) {

        Drone bestDrone = null;

        for (Drone drone : drones) {

            if (drone.getMaxRange() >= mission.getDistance()) {

                if (bestDrone == null ||
                        drone.getBattery() > bestDrone.getBattery()) {

                    bestDrone = drone;
                }
            }
        }

        return bestDrone;
    }
}