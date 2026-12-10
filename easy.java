import java.util.*;
public class easy {
  //rearrange arrray such that even positioned are greater than odd
  
  public static ArrayList<Integer> rearrange(List<Integer> arr){

  Collections.sort(arr);
  int n = arr.size();

  ArrayList<Integer> newArr = new ArrayList<>(Collections.nCopies(n, 0));

  int ptr1 = 0, ptr2 = n-1;
  for(int i =0; i<n; i++){
    if((i+1) % 2 == 0){ // even idx
      newArr.set(i, arr.get(ptr2--));
    }else{
      newArr.set(i, arr.get(ptr1++));
    }
  }
  return  newArr;
} 
public static ArrayList<Integer> rearrange1(ArrayList<Integer> arr){
  int n = arr.size();

  for(int i=1; i<n; i++){
    if((i+1)%2 == 0){
      if(arr.get(i) < arr.get(i-1)){
        Collections.swap(arr, i, i-1);
      }
    }else{
      if(arr.get(i) > arr.get(i-1)){
        Collections.swap(arr, i, i-1);
      }
    }

  }
  return  arr;
}
public static int sumOfAllsubarr(int[] arr){

  int sum =0;
  int n = arr.length;
  for(int i = 0; i<n; i++){
    for(int j=i; j<n;j++){
    
      for(int k =i; k<=j; k++){
          sum += arr[k];
      }
    }
  }
  return sum;
}
public static int sumOfAllsubarr1(int[] arr){
  int n= arr.length;
  int result = 0, temp = 0;

  for(int i=0; i<n; i++){
     temp=0;
     for(int j =i; j<n; j++){
      temp =  temp + arr[j];
      result = result + temp;
     }
  }
  return  result;
}

public static int sumOfAllsubarr2(int[] arr){
  int n =arr.length;
  int result  =0;

  for(int i = 0; i<n; i++){
    result = result + (arr[i] * (i+1) * (n-i));
    
  }
  return result;
}

// stock sell and buy 
public static int maxProfit(int[] arr){
  int  profit = 0;

  for(int i =1; i<arr.length; i++){
    if(arr[i] > arr[i-1]){
      profit += arr[i] - arr[i-1];
    }
  }
  return profit;

}
public static int maxProfit1(int[] arr){
  int n = arr.length;
  int localmax = arr[0];
  int localmin = arr[0];
  int i =0;
  int profit = 0;

  while(i < n-1){
    if(i < n-1 && arr[i] >= arr[i+1]){
      i++;
    }
    localmin = arr[i];
    if(i < n-1 && arr[i] <= arr[i+1]){
      i++;
    }
    localmax = arr[i];
    profit += (localmax- localmin);

  }
  return  profit;
}

public static int uniqueNumber(int[] arr){
  
  for(int i =0; i<arr.length; i++){
     int count =0;
    for(int j =0; j <arr.length; j++){

      if(arr[i] == arr[j]){
        count++;
      }
    }
    if(count == 1){
      return arr[i];
    }
  }
   return -1;
}
// through XOR  bitwise operatoer 
public static int uniqueNumber1(int[] arr){
   Arrays.sort(arr);
   int result = 0;

   for(int i =0; i<arr.length; i++){
    result = result ^ arr[i];

   }
   return result;


}
// missing element in sorted array using XOR  bitwise operation 
public static int missedElm(int[] arr){
  int n = arr.length + 1;
  int xor1 = 0, xor2 = 0;
  for(int i = 0; i<n-1; i++){
    xor2 = xor2 ^ arr[i];
  }
  for(int i = 1; i<= n; i++){
    xor1 = xor1^ i;
  }
  return xor1 ^ xor2;


}
//find missing amd repated element in array 
public static ArrayList<Integer> findTwoElement(int[] arr){
  int n = arr.length;
  int[] freq = new int[n+1];
  int rep = -1;
  int miss = -1;

  for(int i =0; i<n; i++){
    freq[arr[i]]++;
    
  }
  for(int i =1; i<=n; i++){
    if(freq[i] == 0){
      miss = i;
    }
    else if(freq[i] == 2){
      rep = i;
    }
  }

  ArrayList<Integer> result = new ArrayList<>();
  result.add(miss);
  result.add(rep);
  return  result;
}
// // sort subsequence of size 3
// public static ArrayList<Integer> find3No(int[] arr){
//   int n = arr.length;
//   int smaller[] = new int[n];
//   Arrays.fill(smaller,);
//   int min = 0;

//   for(int i = 1; i<n; i++){
//     if(arr[i] <= arr[min]){
//       min = i;
//     }else{
//       smaller[i] = min;
//     }
//   }
//   int[] greater = new int[n];
//   Arrays.fill(greater, -1);
//   int max = n-1;
//   for(int i = n-2;i >= 0; i--){
//     if(arr[i] >= arr[max]){
//       max = i;
//     }else{
//       greater[i] = max;
//     }
//   }
//   for(int i =0; i<n; i++){
//     if(smaller[i] != -1 && greater[i] != -1){
//       return  Arrays.asList(arr[smaller[i]] , arr[i] , arr[greater[i]]);
//     }
//   }
//   return  new ArrayList<>();      
// }

// find the equllibrium index 
public static int findEqullibrium(int[] arr){

  int totalsum =0;
  int leftsum = 0;
  int rightsum = 0;
  for(int i =0; i<arr.length; i++){
    totalsum = totalsum+arr[i];
  }
  for(int i=0; i<arr.length; i++){
    rightsum = (totalsum -( leftsum + arr[i]));
    if(rightsum == leftsum){
        return i;
    }
    leftsum = leftsum+arr[i];
    
  }
  return  -1;
}

public static void main(String[] args) {

  int[] arr = {1,2,0,3};
  System.out.println(findEqullibrium(arr));

  // int[] arr = {1 , 2, 3, 1,5};
  // ArrayList<Integer> ans = findTwoElement(arr);

  // System.out.println(ans.get(0) +" " + ans.get(1));



  // int[] arr = {1, 2 , 4, 5, 6};
  // System.out.println(missedElm(arr));
  // int[] arr = {1 , 2, 1, 4, 2, 3, 5, 6,4, 5,6};// 1 1 2 2 3 4 4 5 5 6 6
  // System.out.println(uniqueNumber1(arr));

  // int[] arr = {100, 180,260,310,40,535,695};
  // System.out.println(maxProfit1(arr));
  // int[] arr = {1,2,3,4};
  // System.out.println(sumOfAllsubarr2(arr));
  // ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,2,1));
  // ArrayList<Integer> res = rearrange1(arr);
  // for(int i : res){
  //   System.out.print(i + " ");
  // }
}

}
