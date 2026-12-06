public class PalindromeChecker {

    public boolean isPalindrome(String str) {
        StringBuilder cleaned = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }

        String forward = cleaned.toString();
        String backward = cleaned.reverse().toString();

        return forward.equals(backward);
    }
}
