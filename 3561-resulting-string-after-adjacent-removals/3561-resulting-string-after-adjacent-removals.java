class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (st.length() > 0) {
                int diff = Math.abs(st.charAt(st.length() - 1) - c);

                // Consecutive in either order, circular alphabet
                if (diff == 1 || diff == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(c);
        }

        return st.toString();
    }
}