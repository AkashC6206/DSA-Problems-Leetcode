class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b)-> a[0]-b[0]);
        // for(int i=0;i<points.length;i++)
        // System.out.println(Arrays.toString(points[i]));
        int cnt = 1;
        for(int idx = 0;idx<points.length-1;idx++){
            if(points[idx][1] >= points[idx+1][0] && points[idx][0] <= points[idx+1][0]){
                if(points[idx][1] < points[idx+1][1]){
                    points[idx+1][1] = points[idx][1];
                }
            }
            else
            {
                cnt++;
            }
        }
        return cnt;
    }
}