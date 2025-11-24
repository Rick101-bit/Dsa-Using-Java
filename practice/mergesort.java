import java.util.Scanner;

public class mergesort {
    static void mergeSort(int[] array,int left,int right){
        int mid =(left+right)/2;
        if(left<right){
            mergeSort(array, left, mid);
            mergeSort(array, mid+1, right);
            merge(array,left,mid,right);

        }


    }
    static void merge(int[] array,int left,int mid,int right){
        int n1 =mid-left +1;
        int n2 =right -mid;
        int[] leftArray =new int[n1];
        int[] rightArray =new int[n2];
        for(int i =0;i<n1;i++){
            leftArray[i] =array[left+i];
        }
        for(int i =0;i<n2;i++){
            rightArray[i] =array[mid+1+i];
        }
        int i =0, j =0, k=left;
        while(i<n1 && j<n2){
            if(leftArray[i]<=rightArray[j]){
                array[k++] =leftArray[i++];
            }
            else{
                array[k++] =rightArray[j++];
            }

        }while (i<n1) {
            array[k++] =leftArray[i++];
            
        }
        while (j<n2) {
            array[k++]= rightArray[j++];
            
        }


    }
    @SuppressWarnings("resouces")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the size of the array ");
        int n =input.nextInt();
        int[] array =new int[n];
        System.out.println("enter the element of the array ");
        for(int i =0;i<n;i++){
            array[i] =input.nextInt();
        }
        System.out.println();
        System.out.println("the array is ");
        for(int i =0;i<n;i++){
            System.out.print(array[i]);
        }
        mergeSort(array, 0, n-1);
        System.out.println("afte rthe array is ");
        for(int i =0;i<n;i++){
            System.out.print(array[i]);
        }

        
    }
    
}
