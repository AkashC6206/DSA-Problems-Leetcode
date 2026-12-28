class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch: s.toCharArray())
        {
            if(st.isEmpty() || st.peek()!=ch)
            {
                st.push(ch);
            }
            else
            {
                st.pop();
            }
            
        }

        char[] res = new char[st.size()];
        for(int idx = st.size()-1;idx>=0;idx--)
        {
            res[idx] = st.pop();
        }
        return new String(res);
    }
}