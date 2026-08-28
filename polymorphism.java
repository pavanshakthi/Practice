class Animal{
    void sound() {
        System.out.println("Animal makes sound");
    }
    void play() {
        System.out.println("Animal plays");
    }
}


class Dog extends Animal{
    void sound() {
        System.out.println("Dog makes sound");
    }
    void play() {
        System.out.println("Dog plays");
    }
}

public class polymorphism {

    public static void main(String[] args) {
        Animal a=new Dog();
        a.sound();
        a.play();
    }

}