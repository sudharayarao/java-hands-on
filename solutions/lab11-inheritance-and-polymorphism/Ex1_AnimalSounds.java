// Lab 11 · Exercise 1 of 5 · Warm-up · Override a method
//
// TASK: Cat and Dog extend Animal. Override sound() so a Cat says "Meow" and a Dog says "Woof".
// TASK: Animal itself still says "...".
// HINT: In class Cat:  @Override String sound() { return "Meow"; }
//
// Check it:  python check.py 11.1      (from the java-hands-on folder)
public class Ex1_AnimalSounds {

    static class Animal {
        String sound() {
            return "...";
        }
    }

    static class Cat extends Animal {
        @Override
        String sound() {
            return "Meow";
        }
    }

    static class Dog extends Animal {
        @Override
        String sound() {
            return "Woof";
        }
    }
}
