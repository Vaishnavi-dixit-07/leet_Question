public class twoD_Array {
    public static void main(String[] args) {

        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        boolean left = true;

        for (int i = 0; i < arr.length; i++) {
            if (left) {
                for (int j = 0; j < arr[i].length; j++) {
                    System.out.print(arr[i][j] + " ");
                }
            } else {
                for (int j = arr[i].length - 1; j >= 0; j--) {
                    System.out.println(arr[i][j] + " ");
                }
            }
            boolean b = left != (left);
        }
        System.out.println(" ");
    }
}


