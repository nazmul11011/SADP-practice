package Behavioral_Design_Pattern.Mediator;

public class Airplane {
    private String callSign;
    private AirTrafficControl tower;

    public Airplane(String callSign, AirTrafficControl tower){
        this.callSign = callSign;
        this.tower = tower;
    }

    public String getCallSign() {
        return callSign;
    }

    public void requestLanding(){
        System.out.println(callSign + ": Requesting permission to land.");
        tower.requestToLand(this);
    }

    public void requestTakeOff() {
        System.out.println(callSign + ": Requesting permission to take off.");
        tower.requestToTakeOff(this);
    }

    public void land() {
        System.out.println(callSign + " is landing...");
    }

    public void takeOff() {
        System.out.println(callSign + " is taking off...");
    }

}
