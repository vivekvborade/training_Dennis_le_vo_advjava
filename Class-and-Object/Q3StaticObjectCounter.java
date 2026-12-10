/*
 * Use a static counter to count how many objects of a class were created.
 */
class CountedObject {
    private static int objectCount = 0;

    CountedObject() {
        objectCount++;
    }

    static int getObjectCount() {
        return objectCount;
    }
}

public class Q3StaticObjectCounter {
    public static void main(String[] args) {
        CountedObject first = new CountedObject();
        CountedObject second = new CountedObject();
        CountedObject third = new CountedObject();

        System.out.println("Objects created: " + CountedObject.getObjectCount());
    }
}
