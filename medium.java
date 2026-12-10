import java.util.*;
public class medium {
  // print product of array allelement except it self 
  public static int[] productExceptSelf(int[] arr){
    int n = arr.length;

    int[] res = new int[n];
    Arrays.fill(res, 1);
    for(int i =0; i<n; i++){
      for(int j =0; j<n; j++){
        if(i != j){
          res[i]  *= arr[j];
        }
      }
    }
    return res;
  } 
  // using prefix and suffix , find productexcptself
  public static int[] productExceptSelf1(int[] arr){
    int n = arr.length;
    int[] prefproduct = new int[n];
    int[] suffproduct = new int[n];
    int[] res = new int[n];

    // find preffix product
    prefproduct[0] = 1;
    for(int i = 1; i<n; i++){
      prefproduct[i] = arr[i-1] * prefproduct[i-1];
    }

    //suffix product
    suffproduct[n-1] = 1;
    for(int j = n-2; j>=0; j--){
      suffproduct[j] = arr[j+1] * suffproduct[j+1];
    }

    // find product for each element 
    for(int i = 0 ; i<n; i++){
      res[i] = prefproduct[i] * suffproduct[i];
    }

    return  res;

  }
  public static void main(String[] args) {
    int[] arr = {1 ,2,3,4,5};
    int[] res = productExceptSelf1(arr);
    for(int i : res){
      System.out.print(i + " ");
    }
  }

}
