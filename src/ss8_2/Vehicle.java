package ss8_2;

public class Vehicle {
    private String name;
    private int speed;

    public Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public Vehicle() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String Start() {
        return "Vehicle ís starting...";
    }

    public void displayInfo() {
        System.out.println("Car Name : " + this.name + ", Speed : " + this.speed + " km/h");
    }

}
