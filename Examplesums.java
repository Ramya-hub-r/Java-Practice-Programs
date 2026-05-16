import java.util.Scanner;
 puclass ExampleProgram{
    public static void main(String[] args) {
        int[] arr = {1,2,3,5};
        System.out.println("Answer");
        for(int i = 0; i<arr.length; i++){
            for(int j = 1; j<arr.length; j++){
                if(arr[j]-arr[i] != 1){
                    System.out.println("Misssing is" + arr[j]+1);
                }
            }
        }
    }
}