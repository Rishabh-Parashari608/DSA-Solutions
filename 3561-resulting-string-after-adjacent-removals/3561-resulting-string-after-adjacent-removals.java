class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (sb.length() > 0) {
                char prev = sb.charAt(sb.length() - 1);
                if (Math.abs(prev - ch) == 1 || Math.abs(prev - ch) == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(ch);
        }

        return sb.toString();
    }
}