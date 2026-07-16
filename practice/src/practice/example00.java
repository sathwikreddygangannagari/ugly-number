package practice;

public class example00 {
	
	public boolean isHarshad(int num) {
		int sum = (num/10) + (num%10);
		if(num%sum==0) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		example00 obj = new example00();
		System.out.println(obj.isHarshad(18)? "Harshad" : "!Harshad");
		
	}

}
