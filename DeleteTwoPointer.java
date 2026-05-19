public class DeleteTwoPointer {
    public static void main(String[] args) {

        int[] a = {1, 2, 3,1,2};
        int[] b = {3,4,1, 4, 5};

        // print first array
        for (int i = 0; i < a.length; i++)
            System.out.print(a[i] + " ");

        // print only new elements from second array
        for (int i = 0; i <\ b.length; i++) {
            int flag = 0;

            for (int j = 0; j < a.length; j++) {
                if (b[i] == a[j]) {
                    flag = 1;
                    break;
                }
            }

            if (flag == 0)
                System.out.print(b[i] + " ");
        }
    }
}
