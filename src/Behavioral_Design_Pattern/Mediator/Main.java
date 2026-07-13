package Behavioral_Design_Pattern.Mediator;

public class Main {
    static void main(String[] args) {
        AirTrafficControl controlTower = new ControlTower();

        Airplane a1 = new Airplane("Flight A123", controlTower);
        Airplane a2 = new Airplane("Flight B456", controlTower);

        a1.requestLanding();
        a2.requestLanding();
        a1.requestTakeOff();
        a2.requestTakeOff();
    }
}
