public class DataTypeExamples {
    public static int squareInt(int x) {
        return x * x;
    }

    public static double average(double a, double b) {
        return (a + b) / 2;
    }

    public static String reverseString(String s) {
        char[] chars = s.toCharArray();
        String reversed = "";
        for (int i = chars.length - 1; i >= 0; i--) reversed += chars[i];
        return reversed;
    }

    public static Contact createSampleContact() {
        return new Contact("Diego", "Santiago, NL", "8123456789");
    }
}
