package ss8_1;

public class Cat extends Animals {
    private String furColor;
    // constructor
    public Cat(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }
    // Ghi đè phương thức
    @Override
    public String makeSound() {
        return "Meow meow";
    }

    // ghi đè phương thức displayInfor
    @Override
    public void displayInfor() {
        super.displayInfor();
        System.out.println("Màu lông : " + furColor );
    }
}
