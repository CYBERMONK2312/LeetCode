class Solution {
     public boolean isPalindrome(String s) {
    return Optional.of(s.toLowerCase().chars()
        .filter(Character::isLetterOrDigit)
        .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
        ).map(sb -> sb.toString().contentEquals(sb.reverse())).orElse(false);
  }
}