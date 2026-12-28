class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> sta = new Stack<>();
        int res = 0;
        for(String ch: operations)
        {
            if(ch.charAt(0)=='+')
            {
                int temp = sta.pop();
                int sum = sta.peek() + temp;
                sta.push(temp);
                sta.push(sum);
            }
            else if(ch.charAt(0)=='C')
            {
                sta.pop();
            }
            else if(ch.charAt(0)=='D')
            {
                sta.push(sta.peek()*2);
            }
            else
            {
                sta.push(Integer.parseInt(ch));
            }
        }
        while(!sta.isEmpty())
        {
            res+=sta.pop();
        }
        return res;
    }
}