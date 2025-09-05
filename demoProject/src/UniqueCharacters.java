import java.util.HashMap;

        public class UniqueCharacters {
        public static void main(String[] args) {
            String input = "PlutoTvStreaming"; // You can change this to any string
            printUniqueCharacters(input);
        }

        public static void printUniqueCharacters(String str) {
            HashMap<Character, Integer> charCount = new HashMap<>();

            // Count occurrences of each character
            for (char c : str.toCharArray()) {
                charCount.put(c, charCount.getOrDefault(c, 0) + 1);
            }

            // Print characters that occur only once
            System.out.println("Unique characters in the string:");
            for (char c : charCount.keySet()) {
                if (charCount.get(c) == 1) {
                    System.out.print(c + " ");
                }
            }
        }
    }


