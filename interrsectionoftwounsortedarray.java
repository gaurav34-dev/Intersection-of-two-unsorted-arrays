import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        System.out.println("enter the limit of first array");
        Scanner scan = new Scanner(System.in);
        int m = scan.nextInt();
        int arr[] = new int[m];
        System.out.println("enter the elements of first array");
        for(int i=0;i < m;i++){
           arr[i] = scan.nextInt(); 
        }
        System.out.println("enter the limit of second array");
        int n = scan.nextInt();
        int brr[] = new int[n];
        System.out.println("enter the elements of second array");
        for(int i=0;i < n;i++){
           brr[i] = scan.nextInt(); 
        }
        int crr[] = new int[m];
        int k=0;
        for(int i=0;i < m;i++){
            for(int j=0;j < n; j++){
                if(arr[i] == brr[j]){
                    crr[k] = arr[i];
                    k++;
                    break;
                }
            }
        }
        
        System.out.println("display the intersection of first and second arrays");
        for(int i=0;i < k; i++){
            System.out.println(crr[i]);
        }
        
        
    }
}