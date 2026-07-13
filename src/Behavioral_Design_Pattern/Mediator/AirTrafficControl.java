package Behavioral_Design_Pattern.Mediator;

// Mediator interface
interface AirTrafficControl {
    void requestToLand(Airplane airplane);
    void requestToTakeOff(Airplane airplane);
}

