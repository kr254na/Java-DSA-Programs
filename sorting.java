import java.util.*;
public class sorting{
    int n;
    int arr[];

    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        n=sc.nextInt();
        arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    }
    void display(){
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
    void bubblesort(){
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    arr[j]=arr[j]^arr[j+1];
                    arr[j+1]=arr[j]^arr[j+1];
                    arr[j]=arr[j]^arr[j+1];
                }
            }
        }
    }
    void selectionsort(){
        for(int i=0;i<n-1;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[min]>arr[j])
                min=j;
            }
            if(min!=i){
                arr[i]=arr[i]^arr[min];
                arr[min]=arr[i]^arr[min];
                arr[i]=arr[i]^arr[min];
            }
        }
    }
    void insertionsort(){
        for(int i=1;i<n;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j--];
            }
            arr[j+1]=key;
        }
    }
    public static void main(String args[]){
        sorting ob=new sorting();
        ob.input();
        ob.insertionsort();
        ob.display();
    }
}