class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        char prev = 'a';
        for(Character ch : s.toCharArray()){
            if(ch >= 'a' && ch <= 'z'){
                sb.append(ch);
                prev =  ch;
            } 
            else {
                sb.append((char)(prev + Character.getNumericValue(ch)));
                System.out.print(Character.getNumericValue(ch));
            }
        }
        return sb.toString();
    }
}