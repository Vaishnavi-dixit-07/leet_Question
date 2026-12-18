public class Mountain {
    public static void main(String[] args) {
        int[] arr = {0, 2, 1, 0};
        int ans = peakIndexMountainArray(arr);
        System.out.println(ans);
    }



    public static int peakIndexMountainArray(int[] arr) {
        int start =0;
        int end = arr.length-1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(arr[mid]>arr[mid+1]){
                //you are i decreasing part in array
                end=mid;
            }else {
                start = mid + 1;
            }

        }
        return start;

    }
}
