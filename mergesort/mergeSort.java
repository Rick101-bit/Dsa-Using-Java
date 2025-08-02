import java.util.Scanner;

public class mergeSort {
    public static void Merge(int[] array,int l,int mid,int r){
        //generate size of the two subarray 
        int n1 =mid -l +1;
        int n2 = r -mid;
        // generate two array 
        int[] left =new int[n1];
        int[] right =new int[n2];
        // copy the element of that array
        for(int i = 0;i<n1;i++){
            left[i] =array[l+i];
        }
        for(int j =0;j<n2;j++){
            right[j] =array[mid+1+j];
        }
        int i =0; int j =0; int k =l;
        //merging them 
        while(i<n1 && j<n2){
            if(left[i]<right[j]){
                array[k++] =left[i++];

            }
            else{
                array[k++] =right[j++];
            }

        }
        while (i<n1) {
            array[k++] =left[i++];
            
        }
        while (j<n2) {
            array[k++] =right[j++];
            
        }
    }
    public static void MergeSort(int[] array,int l,int r){
        if(l>=r) return;
        int mid =(l+r)/2;
        MergeSort(array, l, mid);
        MergeSort(array, mid+1, r);
        Merge(array,l,mid,r);
    }
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("enter the size of the array :");
        int size = input.nextInt();
        int[] array =new int[size];
        System.out.println("ente the element of the array ");
        for(int i =0;i<size;i++){
            array[i]= input.nextInt();
        
        }
        System.out.println();
        System.out.println("the actual array is");
        for(int i =0;i<size;i++){
            System.out.print(array[i]+" ");
        }
        MergeSort(array,0,array.length-1);
        System.out.println("after sorting the array is ");
        for(int i =0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }


    }
    
}
