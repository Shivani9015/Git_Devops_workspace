

class Abstract_2 extends Abstract_1
	{
		void get(int x,int y) {
			this.x=x;
			this.y=y;
		}
		void display() {
			System.out.println("display");
		}
		public static void main(String...args) {
			Abstract_2 a= new Abstract_2();
			a.display();
			
		}

}
