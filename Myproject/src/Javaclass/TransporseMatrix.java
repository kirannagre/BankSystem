package Javaclass;




public class TransporseMatrix {

	public static void main(String[]args) {
		int [][] original= {
				{1, 2, 3},
				{4, 5, 6}
		};
		int row= original.length;
		int col= original[0].length;
		
		System.out.println("original matrix:"+original);
		for(int i=0; i< row ;i++) {
		for(int j=0; j <col;j++) {
			System.out.print(original[i][j]+"  ");
		}
		System.out.println();
			
		
	}
		int [][]Transporse= new int[col][row];
		for(int i=0; i<row;i++) {
		for(int j=0; j<col;j++);{
			int[][] Transpors = new int[col][row]; 	
		}
		}
		System.out.println("\n original matrix");
		for(int i=0; i<col; i++) {
	   for(int j=0; j<row; j++) {
		   
		   System.out.println("Transpors[i][j]");
	   }
		   System.out.println();
	   }
		}

	   
}
		