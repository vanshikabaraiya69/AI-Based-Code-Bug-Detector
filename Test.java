public class Test {
    public static void main(String[] args) {
        String first = "hello";
        String second = "hello";
        if (first == second) { // TODO use a proper string comparison
            System.out.println("Same");
        }
        try {
            int value = 10 / 0;
        } catch (Exception ignored) {
        }
    }
}
