package Behavioral_Design_Pattern.Mediator;

public class ControlTower implements AirTrafficControl{
    private boolean runwayAvailable = true;

    @Override
    public void requestToLand(Airplane airplane) {
        if (runwayAvailable) {
            System.out.println("Tower: Runway is clear. " + airplane.getCallSign() + " you are cleared to land.");
            runwayAvailable = false; // Occupied until plane lands
            airplane.land();
            runwayAvailable = true; // Free again
        } else {
            System.out.println("Tower: Runway occupied. " + airplane.getCallSign() + " please hold.");
        }
    }

    @Override
    public void requestToTakeOff(Airplane airplane) {
        if (runwayAvailable) {
            System.out.println("Tower: Runway is clear. " + airplane.getCallSign() + " you are cleared for takeoff.");
            runwayAvailable = false;
            airplane.takeOff();
            runwayAvailable = true;
        } else {
            System.out.println("Tower: Runway occupied. " + airplane.getCallSign() + " please wait.");
        }
    }
}
