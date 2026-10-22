public class KadanesAlgoVariation {
    static class solution {
        public static int minSubarraySum(int[] arr) {
            // code here
            for(int i=0;i<arr.length;i++){
                arr[i] = -1 * arr[i];
            }
            int sum = 0;
            int max = 0;

            for(int i=0;i<arr.length;i++){
                sum += arr[i];
                if(sum<0) sum = 0;

                max = Math.max(max,sum);
            }
            if(max!=0) return max*-1;
            max = Integer.MAX_VALUE;
            for(int i=0;i<arr.length;i++){
                if(arr[i]<=0) max = Math.min(arr[i]*-1,max);
            }
            return max;
        }
    }

    static void main() {
        System.out.println(solution.minSubarraySum(new int[]{1,-2,-6,4,-6,2,3,-1}));
    }
}
