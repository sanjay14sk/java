java
public class ReverseSentence {
    public static void main(String[] args) {
        // Step 1: Original input
        String input = "Amazon development centre,Chennai";

        // Step 2: Convert to lowercase (optional)
        input = input.toLowerCase();

        // Step 3: Split the string by spaces
        String[] words = input.split(" ");

        // Step 4: Get word count
        int wordCount = words.length;
        System.out.println("Word Count: " + wordCount);

        // Step 5: Reverse and print
        System.out.print("Reversed Sentence: ");
        for (int i = wordCount - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
    }
}
