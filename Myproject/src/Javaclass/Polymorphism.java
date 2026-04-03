package Javaclass;


	class TeamA{
		  public 	void members(int a,int b)
			{
				System.out.println("Calculation perform two members in Team A: "+(a+b));
			}
		}

		//class B
		class TeamB extends TeamA{
			public void members(int c,int d ,int e) {
				System.out.println("Calculation perform by three members in Team B: "+(c+d+e));
			}
		}


		//class C
		class TeamC extends TeamB{
			public void members(int n1,int n2,int n3,int n4) {
				System.out.println(n1+n2+n3+n4);
			}
		}


		public class Polymorphism {

			public static void main(String[] args) {
				TeamC obj1=new TeamC();
				obj1.members(10, 10, 10, 10);
				obj1.members(10, 15, 15);
				obj1.members(20, 20);

			}


}
