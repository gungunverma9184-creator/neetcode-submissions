class Solution {
    public void reverse(StringBuilder sb, int i, int j) {
        while(i<j) {
            char temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, temp);
            i++;
            j--;
        }
    }
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++) {
            sb.append(s.charAt(i));
        }
        // reverse(sb, 0, sb.length()-1);
        int i = 0, j = 0;
        while(i<sb.length()) {
            while(j<sb.length() && sb.charAt(j)!=' ') {
                j++;
            }
            int start = i, end = j-1;
            reverse(sb, start, end);
            i = j+1;
            j = i;
        }
        return sb.toString();
    }
}
