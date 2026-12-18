/*
 * Add a default method stop() to Playable and override it in one class only.
 */
interface PlayableWithStop {
    void play();

    default void stop() {
        System.out.println("Playback stopped.");
    }
}

class StopGuitar implements PlayableWithStop {
    @Override
    public void play() {
        System.out.println("Playing the guitar.");
    }

    @Override
    public void stop() {
        System.out.println("Guitar playing stopped.");
    }
}

class StopPiano implements PlayableWithStop {
    @Override
    public void play() {
        System.out.println("Playing the piano.");
    }
}

public class Q3PlayableDefaultStop {
    public static void main(String[] args) {
        PlayableWithStop guitar = new StopGuitar();
        PlayableWithStop piano = new StopPiano();

        guitar.play();
        guitar.stop();
        piano.play();
        piano.stop();
    }
}
