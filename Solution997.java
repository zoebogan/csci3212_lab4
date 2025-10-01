/*  Tracking who is trusted and who isn't 
    then you iterate through the array checking if
    the count trust is equal to n - 1 if yes then return 
    the person's index if not return -1 if no judge exists
*/
public class Solution997 {
    class Solution {
        public int findJudge(int n, int[][] trust) {
            int[] count = new int[n + 1];
            for (int[] t: trust) {
                count[t[0]]--;
                count[t[1]]++;
            }
            for (int i = 1; i <= n; i++) {
                if (count[i] == n - 1) return i;
            }
            return -1;
        }
    }
}