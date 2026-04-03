package Javaclass;



public class Two_dimensional {
	
	public static void main(String [] args) {
		System.out.println("2-D Array");
		System.out.println("Rows or Columns, Matrix form , Taublar form");
		
		//datatype arrayname [][]=new datatype[rows] [columns];
		String name[][]=new String[2][2];
		
		//declaration array
		name[0][0]="id";
		name[0][1]="name";
		name[1][0]="1";
		name[1][1]="Niyaz";

		System.out.println(name[0][0]+"  "+name[0][1]);
		System.out.println(name[1][0]+"  "+name[1][1]);
		
		System.out.println("--------------------------------------");
		
		//Initialization
		System.out.println(" Matrix form of Array ");
		int numbers[][]= {{1,2,3},{4,5,6}};
		for(int i=0;i<2;i++)//rows
		{
			for(int j=0;j<3;j++)//columns
			{
				System.out.print(numbers[i][j]+" ");
			}
			System.out.println();
		}
		

		System.out.println("--------------------------------------");
		
		//H.W:  Transpose of Matrix-> print Original Matrix first then print its transpose after that
		
		//Multi-dimensional:It is a combination of two or more two dimensional array.
		
		int arr1[][]= {{2,3},{4,5}};
		int arr2[][]= {{6,7},{8,9}};
		int arr4[][]=new int[2][2];
		
		//condition for array.
		for(int m=0;m<2;m++)
		{
			for(int n=0;n<2;n++)
			{
				//formula
				arr4[m][n]=arr1[m][n]*arr2[m][n];
			}
					
		}
		
		
		//result loop for multiplication of array.
		for(int m=0;m<2;m++)
		{
			for(int n=0;n<2;n++)
			{
			   System.out.print(arr4[m][n]+" ");
			}
			   System.out.println();
							
		}
				
		}
	

	
	
	
	
	
	
	
	
	

}
