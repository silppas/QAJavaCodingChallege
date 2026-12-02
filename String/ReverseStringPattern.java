
public class ReverseStringPattern {

    public static void main(String[] args) {

        String input = "try to reverse string";

        // Store the original word lengths
        String[] words = input.split(" ");

        // Remove spaces from the input
        String withoutSpaces = input.replace(" ", "");

        // Reverse the complete string
        String reversed = new StringBuilder(withoutSpaces)
                .reverse()
                .toString();

        StringBuilder output = new StringBuilder();

        int index = 0;

        // Reinsert spaces based on original word lengths
        for (String word : words) {

            int length = word.length();

            output.append(reversed, index, index + length);

            output.append(" ");

            index += length;
        }

        System.out.println("Input  : " + input);
        System.out.println("Output : " + output.toString().trim());
    }
}
