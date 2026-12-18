
public class Ceiling{
    public static void main(String[] args){
        int[] arr ={2,3,4,8,9,12,14,16,18,20};
        int target = 15;
        int ans = ceiling( arr, target );
        System.out.println(ans);

    }
    // find the smallest number>=target
    //return the index
    //return -1 if it does not exist
    static int ceiling(int[] arr, int target) {
        //but what if the target is greater than the greatest in the array
        if(target>arr[arr.length-1]){
            return -1;
        }
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            // int mid = (start + end)/2; might be possible that (start+end) exceed the range of integer
            int mid = (start + end)/ 2;
            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }


        }
        return start;

    }


}
