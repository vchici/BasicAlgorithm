import java.util.Arrays;

public class sort {
    public static void main(String[] args) {
        QuickSort.quickSort(0, 8);
        QuickSort.printArr();
        MergeSort.mergeSort(0, 8);
        MergeSort.printArr();
        BubbleSort.bubbleSort();
        BubbleSort.printArr();
    }
}

// 快速排序
class QuickSort {
    public static int[] arr = new int[] {3,5,2,6,9,1,4,7,8};
    public static void quickSort(int left, int right) {
        if (left >= right) return;
        int l = left;
        int r = right;
        int pivot = arr[left];
        while (l < r) {
            while (r > l && arr[r] >= pivot) --r;
            if (r > l) {
                arr[l] = arr[r];
            }
            while (l < r && arr[l] <= pivot) ++l;
            if (r > l) {
                arr[r] = arr[l];
            }
        }
        arr[l] = pivot;
        quickSort(left, l-1);
        quickSort(l+1, right);
    }
    public static void printArr() {
        Arrays.stream(arr).forEach(a -> System.out.print(a + " "));
    }
}

// 冒泡排序
class BubbleSort {
    public static int[] arr = new int[] {3,5,2,6,9,1,4,7,8};
    public static void bubbleSort() {
        for (int i = 0; i < arr.length; ++i) {
            boolean swaped = false;
            for (int j = 0; j < arr.length - i - 1; ++j) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaped = true;
                }
            }
            if (!swaped) {
                break;
            }
        }
    }
    public static void printArr() {
        Arrays.stream(arr).forEach(a -> System.out.print(a + " "));
    }
}

// 归并排序
class MergeSort {
    public static int[] arr = new int[] {3,5,2,6,9,1,4,7,8};
    public static void mergeSort(int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(left, mid);
        mergeSort(mid+1, right);
        sort(left, mid, right);
    }
    public static void sort(int left, int mid, int right) {
        int[] temp = new int[right-left+2];
        int l = left;
        int r = mid+1;
        int k = 0;
        while (l <= mid && r <= right) {
            if (arr[l] <= arr[r]) temp[k++] = arr[l++];
            else temp[k++] = arr[r++];
        }
        while (l <= mid) {
            temp[k++] = arr[l++];
        }
        while (r <= right) {
            temp[k++] = arr[r++];
        }
        int i = 0;
        while (i < k) {
            arr[left+i] = temp[i++];
        }
    }
    public static void printArr() {
        Arrays.stream(arr).forEach(a -> System.out.print(a + " "));
    }
}