class Solution {
    public int twoCitySchedCost(int[][] costs) {
        Arrays.sort(costs, (a,b) -> (a[0]-a[1])-(b[0]-b[1]));
        int cost=0;

        int n=costs.length;
        for(int idx=0;idx<costs.length;idx++)
        {
            if(idx<n/2)
            {
                cost+=costs[idx][0];
            }
            else cost+=costs[idx][1];
        }
        return cost;
    }
}