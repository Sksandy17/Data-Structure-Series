class Solution {
    public String clearDigits(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch>='a' && ch<='z')
                st.push(ch);
            else if(ch>='0' && ch<='9'){
                if(!st.isEmpty())
                    st.pop();
            }
        }
        String res = "";
        for(int i=0; i<st.size(); i++){
            char d = st.get(i);
            res += d;
        }
        return res;
    }
}
