import java.io.IOException;

public class Main {

    public static void method() {
        int[] i = new int[10];
        System.out.println(i[11]);
    }

    /* Do not change code below */
    public static void main(String[] args) {
        try {
            method();
        } catch (RuntimeException e) {
            System.out.println("RuntimeException");
        } catch (Exception e) {
            System.out.println("Exception");
        }
    }
}