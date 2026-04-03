package collection;

/*
 1)Bubble sort(we push largest element in last
 2)Selection sort:(we pick smallest element put in first.(One swap per iteration)
 3)Insertion sort
 
 
 */

ubplic class ArrayExample {
	
	//function of  array 
	public static void printArray(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
  public static void main(String [] args) {
           int arr[]= {7,8,3,1,2};
           
           //time complexity =0(n^2)
           
           //bubble sort
           for(int i=0;i<arr.length-1;i++) {
        	   for(int j=0;j<arr.length-i-1;j++) {
        		   if(arr[j]>arr[j+1]) {
        			   //swap
        			   int temp=arr[j];
        			   arr[j]=arr[j+1];
        			   arr[j+1]=temp;
        		   }
        	   }
           }
           printArray(arr);
  }
}
