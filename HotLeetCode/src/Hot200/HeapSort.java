package Hot200;

import java.util.Arrays;

public class HeapSort {
    public static void main(String[] args) {
        int[] arr=new int[]{3,2,1,5,6,4};
        heapSort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(arr[arr.length-2]);
    }
    public static void BigHeapGen(int[] arr,int len,int father){
        int largest=father;
        int left=father*2+1;
        int right=father*2+2;
        if(left<len&&arr[left]>arr[largest]){
            largest=left;
        }
        if(right<len&&arr[right]>arr[largest]){
            largest=right;
        }
        //发生了交换
        if(largest!=father){
            int temp=arr[father];
            arr[father]=arr[largest];
            arr[largest]=temp;
            BigHeapGen(arr,len,largest);
        }
    }
    public static void heapSort(int[] arr){
        int len= arr.length;
        for (int i=len/2;i>=0;i--){
            BigHeapGen(arr,len,i);
        }
        for(int i=len-1;i>=0;i--){
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;
            BigHeapGen(arr,i,0);
        }
    }
}
