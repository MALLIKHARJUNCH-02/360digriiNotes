class InnerAnagram {

    public boolean checkAnagram(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < str1.length(); i++) {
            freq[str1.charAt(i) - 'a']++;
            freq[str2.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}

public class Anagram {
    public static void main(String[] args) {
        // String str1 = "listen";
        // String str2 = "silent";

        String str1 = "hello";
        String str2 = "world";

        InnerAnagram in = new InnerAnagram();

        System.out.println(in.checkAnagram(str1, str2));

    }
}
