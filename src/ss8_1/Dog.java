package ss8_1;

public class Dog extends Animals{
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }
    // Ghi đè phương thức trả về âm thanh
    @Override
    public String makeSound() {
        return "Woof Woof";
    }

    // Ghi đè phương thức displayInfor

    @Override
    public void displayInfor() {
        super.displayInfor();
        System.out.println("Giống chó : " + breed);
    }

}
