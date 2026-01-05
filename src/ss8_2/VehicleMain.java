package ss8_2;

public class VehicleMain {
    public static void main(String[] args) {
        // tạo mảng lưu vehicle

        Vehicle[] vehicleArr =  new Vehicle[2];
        // tạo đối tượng vehicle
        Vehicle car1 = new Car("Toyota",120);
        Vehicle bike1 = new Bike("Yamaha", 80);

        vehicleArr[0] = car1;
        vehicleArr[1] = bike1;

        // Hiển thị ra thông tin của đối tượng
        for (Vehicle v : vehicleArr) {
            System.out.println(v.Start());
            v.displayInfo();
            System.out.println();
        }
    }
}
