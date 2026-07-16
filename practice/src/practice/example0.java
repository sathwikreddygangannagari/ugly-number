package practice;

public class example0 {
	public boolean isUgly(int num) {
		if(num%2==0 || num%3==0 || num%5==0) {
			return true;
		}
	
	return false;
	}
	public static void main(String[] args) {
	example0 obj = new example0();
	System.out.println(obj.isUgly(11)? "ugly" : "!Ugly");
		}

}

