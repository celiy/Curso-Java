package Abstract_Classes_Interfaces.Example_1;

public class Cat extends Animal implements AnimalStuff {
    @Override
    public void makeNoise() {
        System.out.println("Meow");
    }

    @Override
    public void poop() {
        System.out.println("phourubrrbbub");
    }
}
