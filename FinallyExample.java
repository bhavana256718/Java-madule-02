public class FinallyExample {
    public static void main(String[] args) {
        try {
            int a = 10 / 2;
            System.out.println(a);
        } catch (Exception e) {
            System.out.println("Error handled");
        } finally {
            System.out.println("Program completed");
        }
    }
}
