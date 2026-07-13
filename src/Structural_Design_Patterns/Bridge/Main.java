package Structural_Design_Patterns.Bridge;

interface Device {
    void turnOn();
    void setVolume(int volume);
}

class Radio implements Device {
    @Override
    public void turnOn() {
        System.out.println("Radio is ON");
    }

    @Override
    public void setVolume(int volume) {
        System.out.println("Radio volume set to " + volume);
    }
}

class TV implements Device {
    @Override
    public void turnOn() {
        System.out.println("TV is ON");
    }

    @Override
    public void setVolume(int volume) {
        System.out.println("TV volume set to " + volume);
    }
}

abstract class RemoteController {
    Device device;

    public RemoteController(Device device) {
        this.device = device;
    }

    abstract void power();
    abstract void volumeUp();
}

class BasicRemote extends RemoteController {
    public BasicRemote (Device device) {
        super(device);
    }

    @Override
    void power() {
        device.turnOn();
    }

    @Override
    void volumeUp() {
        device.setVolume(20);
    }
}

class AdvancedRemote extends RemoteController {
    public AdvancedRemote(Device device) {
        super(device);
    }

    @Override
    void power() {
        device.turnOn();
    }

    @Override
    void volumeUp() {
        device.setVolume(20);
    }

    public void mute() {
        device.setVolume(0);
    }
}

public class Main {
    static void main(String[] args) {
        Device tv = new TV();
        Device radio = new Radio();

        RemoteController rm1 = new BasicRemote(tv);
        RemoteController rm2 = new AdvancedRemote(radio);

        rm1.power();
        rm1.volumeUp();

        rm2.power();
        rm2.volumeUp();
        ((AdvancedRemote) rm2).mute();
    }
}
