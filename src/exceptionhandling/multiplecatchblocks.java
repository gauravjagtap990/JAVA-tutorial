package exceptionhandling;

public class multiplecatchblocks {

	public static void main(String[] args) {
		
		String s=null;
		try {
		System.out.println(s.length());
		}
		
//		catch(ArithmeticException e) {
//			System.out.println("invalid value");
//		}
//		catch(NullPointerException e) {
//			System.out.println("invalid value");
//		}
		
		catch(Exception e)
		{
			System.out.println("invalid value");
		}
		System.out.println("prog ended");

	}

}
