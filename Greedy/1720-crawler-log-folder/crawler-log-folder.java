class Solution {
    public int minOperations(String[] logs) {
        Stack<String> st = new Stack<>();

        for(String folder: logs)
        {
            if(folder.equals("./"))
            {
                continue;
            }
            else if(folder.equals("../"))
            {
                if(st.isEmpty()) continue;
                st.pop();
            }
            else
            {
                // System.out.println(folder);
                st.push(folder);
            }
        }
        return st.size();
    }
}