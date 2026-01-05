package ss8_1;

public class Animals {
    private String name;
    private int age;

    public Animals(String name, int age) {
        if (name.isEmpty()) {
            System.out.println("Tên không được để trống!!");
        }
        if(age < 0) {
            System.out.println("Tuổi không hợp lệ!!!");
        }
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age < 0) {
            System.out.println("Tuổi không hợp lệ!!!");
        }
        this.age = age;
    }
    public void displayInfor() {
        System.out.println("Tên : " + name + ", Tuổi : " + age);
    }
    public String makeSound() {
        return "Some generic sound";
    }
}
