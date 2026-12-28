package Practice;

class Thread_1 extends Thread
{
	@Override
		public void run(){
			for (int  i=1;  i<=5;  i++ )
			{
				System.out.println("Thread 1");
			}
		}
}
class Thread_2 extends Thread
{
	@Override
		public void run(){
			for (int  i=1;  i<=5;  i++ )
			{
				System.out.println("Thread 2");
			}
		}
}
class Thread_3 extends Thread
{
	@Override
		public void run(){
			for (int  i=1;  i<=5;  i++ )
			{
				System.out.println("Thread 3");
			}
		}
}
class Priority 
{
	public static void main(String[] args) 
	{
		Thread_1 t1 = new Thread_1();
		Thread_2 t2 = new Thread_2();
		Thread_3 t3 = new Thread_3();
		
		t1.setPriority(Thread.MIN_PRIORITY);		// Lowest Priority 1
		t2.setPriority(Thread.NORM_PRIORITY);   // Normal Priority 5
		t3.setPriority(Thread.MAX_PRIORITY);   	// Highets  Priority 10
		
		t1.start();
		t2.start();
		t3.start();
	}
}
