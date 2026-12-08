package Abstract_Classes_Interfaces.Example_1;

// An abstract class can only be used to be inherited.
public abstract class Animal {
    int age;
    String name;

    // An abstract method can only be used to be implemented.
    // When creating a Class that extends this one
    // it will *FORCE* that class to implement this method.
    abstract public void makeNoise();
}
