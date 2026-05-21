package ss11;

abstract class Device {
    protected int id;
    protected String name;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract void turnOn();

    public abstract void turnOff();
}

interface Connectable {
    void connectWifi();
}

interface Chargeable {
    void charge();
}

class SmartPhone extends Device implements Connectable, Chargeable {

    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " đã tắt");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đã kết nối Wifi");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang sạc");
    }
}

class Laptop extends Device implements Connectable, Chargeable {

    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " đã tắt");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đã kết nối Wifi");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang sạc");
    }
}

class Television extends Device implements Connectable {

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " đã tắt");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đã kết nối Wifi");
    }
}

public class Gioi2 {
    public static void main(String[] args) {

        Device[] devices = new Device[3];

        devices[0] = new SmartPhone(1, "iPhone");
        devices[1] = new Laptop(2, "Dell");
        devices[2] = new Television(3, "Samsung TV");

        for (Device device : devices) {

            device.turnOn();

            if (device instanceof Connectable) {

                Connectable connectable = (Connectable) device;

                connectable.connectWifi();
            }

            if (device instanceof Chargeable) {

                Chargeable chargeable = (Chargeable) device;

                chargeable.charge();
            }

            device.turnOff();

            System.out.println("-------------------");
        }
    }
}