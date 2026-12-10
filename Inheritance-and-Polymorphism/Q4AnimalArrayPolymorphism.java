/*
 * Store different Animal objects in one array and call sound() on each.
 */
class ArrayAnimal {
    void sound() {
        System.out.println("The animal makes a sound.");
    }
}

class ArrayDog extends ArrayAnimal {
    @Override
    void sound() {
        System.out.println("The dog barks.");
    }
}

class ArrayCat extends ArrayAnimal {
    @Override
    void sound() {
        System.out.println("The cat meows.");
    }
}

class ArrayCow extends ArrayAnimal {
    @Override
    void sound() {
        System.out.println("The cow moos.");
    }
}

public class Q4AnimalArrayPolymorphism {
    public static void main(String[] args) {
        ArrayAnimal[] animals = {new ArrayDog(), new ArrayCat(), new ArrayCow()};

        for (ArrayAnimal animal : animals) {
            animal.sound();
        }
    }
}
