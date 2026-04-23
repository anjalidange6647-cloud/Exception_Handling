//package Exceptionhandling;
public class Multiplaecatch {

	
	public static void main(String[] args) {
		try {
			int arr[]=new int[10];
			arr[2]=5;
			arr[0]=98;
		   arr[65]=90;
		}
//		catch(ArrayIndexOutOfBoundsException e) {
//			System.out.println(e.getMessage());
//		}
//		catch(NegativeArraySizeException i) {
//			System.out.println(i.getMessage());
//}
		//we can do like given below to handle exception
		catch(ArrayIndexOutOfBoundsException|NegativeArraySizeException n) {
			System.out.println(n.getMessage());
		}
		System.out.println("good");
		System.out.println("delighted");
	}
}
