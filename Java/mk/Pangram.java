public class Pangram {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog";
        // String str = "Hello World";

        String check = str.toLowerCase();
        boolean isPangram = true;

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (!check.contains(String.valueOf(ch))) {
                isPangram = false;
                break;
            }
            isPangram = true;
        }

        if (isPangram) {
            System.out.println("Is Pangram");
        } else {
            System.out.println("Not Pangram");
        }
    }
}
