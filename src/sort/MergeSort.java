package sort;

public class MergeSort {
    static void mergeSortImpl(int[] arr, int left, int right){
        if (left >= right) return; // 递归终止条件（一个元素不用排）

        int mid = left + (right - left) / 2;

        // 递归排左半部分
        mergeSortImpl(arr, left, mid);

        // 递归排右半部分
        mergeSortImpl(arr, mid + 1, right);

        // 合并两个有序区间
        merge(arr, left, mid, right);
    }
    public static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1]; // 临时数组
        int i = left;     // 左区间指针
        int j = mid + 1;  // 右区间指针
        int k = 0;        // 临时数组指针

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        for (int t = 0; t < temp.length; t++) {
            arr[left + t] = temp[t];
        }
    }
    public static void printArray(int[] arr) {
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6};
        System.out.println("排序前：");
        printArray(arr);

        mergeSortImpl(arr, 0, arr.length - 1);

        System.out.println("排序后：");
        printArray(arr);
    }
}
