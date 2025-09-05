package PracticeSession;

public class Nothing {

    public static void main(String[] args) {

        String input = "aabbbaaaaaaaabbbaaabbbaaa";
        int countA = 0;
        int countB = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == 'a') {
                countA++;
            } else if (c == 'b') {
                countB++;
            }
        }

        System.out.println("Number of 'a': " + countA);
        System.out.println("Number of 'b': " + countB);


    }


}
