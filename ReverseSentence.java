java
public class ReverseSentence {
    public static void main(String[] args) {
        // Step 1: Original input
        String input = "Amazon development centre,Chennai";

        // Step 2: Convert to lowercase (optional)
        input = input.toLowerCase();

        // Step 3: Split the string by spaces
        String[] words = input.split(" ");
for(int i=0;i<input.length;i++)
{
system.out.println(words[i]);
}

        }
    }
}
