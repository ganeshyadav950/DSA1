import java.util.*;
class  basic{
public static void reverse(int[] arr){
  int n = arr.length;

  int[] newarr = new int[n];
  
  for(int i = 0; i<n; i++){
    newarr[i] = arr[n-i-1];
  }

  for(int k =0; k<n; k++){
    arr[k]= newarr[k];
    // System.out.print(arr[k] + " ");
    
  }

  
}

public static void reverse1(int[] arr){
  int n = arr.length;
  int i = 0;  int j = n-1;

  while(i < j){
    int swap  =  arr[i];
    arr[i] =  arr[j];
    arr[j] = swap;

    i++;
    j--;

  }
}

public static void reverse2(int[] arr){
  int n = arr.length;
  int i = 0;

  while(i <= 0 || i <n/2 ){
    int swap = arr[i];
    arr[i]  = arr[n-1-i];
    arr[n-1-i] = swap;
    i++;
  } 
}
 public static void reversearray(ArrayList<Integer> arr){
  Collections.reverse(arr);
  
}
// method: siftng the element rght side one by one 
public static void rotate(int[] arr, int d){
  
  int n = arr.length;
  for(int i = 0; i<d; i++){

    int temp = arr[n-1];
    for(int j =n-1; j>0; j--){
      arr[j] = arr[j-1];
    }
    arr[0] = temp;
  }

}

//method : rotation througth extrta array 
public static void rotate1(int[] arr, int d){
  int n = arr.length;
  d =  d%n;
  int[] newarr  = new int[n];

  for(int j=0; j<d; j++){
    newarr[j] = arr[n-d+j];
  }
  for(int i =0; i<n-d; i++){
    newarr[i+d] = arr[i];
  }

  for(int k= 0; k<n; k++){
    arr[k] = newarr[k];
  }
}

// method : juggling algorith is used -> sifting the element in (i+ 1d)%n, (i+2d)%n, (i+3d) .. so on 
public static void rotate2(int[] arr, int d){
  int n =  arr.length;
  d =  d%n;

  // greatest comman devision (gcd)
  int cycles = gcd(n , d);

  for(int i = 0;i <cycles; i++  ){
    int currIdx = i;
    int currElm =  arr[currIdx];

    do { 
      int nextIdx = (currIdx + d)%n;
      int nextElm = arr[nextIdx];

      arr[nextIdx] = currElm;
      currElm =  nextElm;
      currIdx = nextIdx;
        
    } while (currIdx != i );
  }

}
  public static int gcd(int a , int b ){
    while(b != 0){
      int temp = b; 
      b = a%b;
      a = temp;
    }
    return a;
  }
  //method : reverse the arr in n-d , 0-d , 0-n; 
  public static void rotate3(int[] arr, int d){
    int n =  arr.length; 
    d =  d%n;
    rotatereverse(arr, 0, n-d-1);
    rotatereverse(arr, n-d, n-1);
    rotatereverse(arr, 0, n-1);

  }
  public static void rotatereverse(int[] arr, int st ,  int ed){
    while(ed > st){
      int swap =  arr[st];
      arr[st]  =  arr[ed];
      arr[ed] = swap;
      st++;
      ed--;
    }
  }

// method : rotate the  arr elm through right sifting -> through left rotation 
public static void rotateleft(int[] arr, int d){
  int n = arr.length;
  d = d%n;

  for(int i =0;  i<d; i++){

    int ithIdxElm = arr[0];
    for(int j=0;  j<n-1; j++){
      arr[j] = arr[j+1];
    }
    arr[n-1] = ithIdxElm;
  }
} 
//method :  using extera array and leftrotation 
public static void rotateleft1(int[] arr, int d){
  int n = arr.length;
  int newArr[] =  new int[n];
  d = d%n; 

  for(int i = 0; i<n-d; i++){
    newArr[i] =  arr[d+i];
  }
  for(int j = 0;  j<d; j++){
    newArr[n-d+j] = arr[j];
  }
  for(int i = 0; i<n; i++){
    arr[i] =  newArr[i];
  }

} 

//zero at end 
public static void zeroAtend(int[] arr){
  int n  =  arr.length;
  int[] newArr =  new int[n];
  int j = 0;

  for(int i = 0;  i<n; i++){
    if(arr[i] != 0){
      newArr[j++] = arr[i];
    }

  }
  for(int i= 0; i<n;  i++){
    arr[i] =  newArr[i];
    if(newArr[i] == 0){
      arr[i] = 0;
    }
  }
}

public static int  minOperation(int[] arr, int k){
  
  int n = arr.length;
  int maxVal = -1;
  int  totaloperation = 0;
  
  for(int i =0; i<n; i++){
    if(arr[i] >  maxVal){
      maxVal = arr[i];
    }
  }
  for(int i =0; i<n; i++){
    int operation = 0;
    int diff = maxVal - arr[i];

    if(  diff%k == 0){
      operation = diff/k;
      totaloperation += operation;
    }else{
      return -1;
    }
  }
  return  totaloperation;
}


public static int minOperation1(int[] arr, int k){
  int maxVal = Integer.MIN_VALUE;

  for(int i : arr){
    maxVal = Math.max(maxVal, i);
  }

  int operation = 0;

  for(int i=0; i<arr.length; i++){
    if((maxVal-arr[i]) % k != 0){
      return -1;
    }
    operation += (maxVal -i)/k;
  }
  return  operation;
}

// minimum cost to make array size 1 by removeing larger of pairs 
public static int mincost(int[] arr, int k ){
  
  int min = arr[0];

  for(int i=1; i<arr.length; i++){
    if(arr[i] < min){
       min =  arr[i];
    }
  }
  return  (k -1) *min;
}

// find the duplicate in the array in given range k 
public static boolean duplicateinKth(int[] arr, int k){
  int n = arr.length;


  for(int i =0; i<n ; i++){
    for(int j =i+1; j<n; j++){
      if(arr[i] == arr[j] && (j-i) <= k){
        return  true;

      }
    }
  }
  return false;
}
//using hashset
public static boolean  duplicateinKth1(int[] arr, int k){

  HashSet<Integer> set = new HashSet<>();

  for(int i=0; i<arr.length; i++){
    if(set.contains(arr[i])){
      return  true;
    }
    set.add(arr[i]);
    if( i >= k){
      set.remove(arr[i-k]);
    }
  }
  return false;
}



public  static void main(String[] args){

  int[] arr = {1,2,3,4,1,2,3,4};
  int k = 4;
  if(duplicateinKth1(arr, k) == true){
    System.out.println(" yes exist");
  }else{
    System.out.println("not exist ");
  }
  // System.out.println(duplicateinKth(arr, k) ? "exist" : "notexist");
  


  // System.out.println(mincost(arr, k));

  // minoperation 
  // int[] arr =  {4,7,19,16};
  // int k = 3;
  // System.out.println(minOperation(arr, k));
  // System.out.println(minOperation(arr, k));
  // for(int i = 0 ; i<n; i++){
  //   System.out.println();
  // }
 
  
  // zeroAtEnd
  // int[] arr = {1,0, 2,0, 0, 3, 4,5 };
  // zeroAtend(arr);
  // for(int i =0; i<arr.length; i++){
  //   System.out.print(arr[i] + " ");
  // }

  // //rotate
  // int arr[] = {1, 2, 3, 4, 5};
  // int d= 2;
  // // rotate3(arr, d);
  // rotateleft1(arr, d);
  // for(int i=0; i<arr.length; i++){
  //   System.out.print(arr[i] + "  ");
  // }
  //reverse
  // // int arr[] = {1 , 2 , 5 , 6 ,7};
  // // reverse2(arr);
  // ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(41,5,7, 9, 3, 2 , 1));
  // reversearray(arr);
  
  // for(int i = 0; i<arr.size(); i++){
  //   System.out.print(arr.get(i) + " ");
  // }


}
}
