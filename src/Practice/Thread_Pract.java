package Practice;

class A_1 extends Thread
{
	@Override 
	public void run(){
		for(int i=0; i<=10; i++){
			System.out.println("Value"+i);
		}
	}
}

class Thread_Pract
{ public static void main(String[] args)
	{
		A_1 a = new A_1();
		a.start();
	}
}
