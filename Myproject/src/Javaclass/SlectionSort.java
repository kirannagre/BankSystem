package Javaclass;

public class SlectionSort {
	
	public static void main(String [] args)
	{
       
		int arr[]= {23,67,45,89,12};
		int temp=0;int i=0,j=0;
		for( i=0;i<arr.length-1;i++)
		{
          for( j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;

				}

			}
		}
		
		System.out.println("Selection sort");
		
		for( i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
				
		}
		
		
		
	}

}
