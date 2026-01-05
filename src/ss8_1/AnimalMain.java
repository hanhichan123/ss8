package ss8_1;

public class AnimalMain {
    public static void main(String[] args) {
        // Tạo mảng lưu động vật
        Animals[] animalArr = new  Animals[2];

        // Tạo đối tượng
        Dog dog1 = new Dog("Bubby",2, "Golden Retriever");
        Cat  cat1 = new Cat("Whiskers", 2, "Ghi");
        animalArr[0] = dog1;
        animalArr[1] = cat1;

        // hiểm thị thông tin của đối tượng
        for(Animals a : animalArr){
            a.displayInfor();
            System.out.println("Âm thanh : " + a.makeSound());
            System.out.println();
        }
    }
}
