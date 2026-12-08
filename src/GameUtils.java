public class GameUtils {
    public static void pause(int amount) {
        try {
            Thread.sleep(amount); // Pause for 1 second
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        }
}
