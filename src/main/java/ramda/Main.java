package ramda;

public class Main {

	public static void main(String[] args) {
//		MyFunctionalInterface fi = () -> System.out.println("method()");
//		fi.method();
	
//		MyFunctionalInterface fi = (x, s)  -> {
//			System.out.println(x+s);
//		};
//		fi.method(100 , "가나다");
		
		MyFunctionalInterface fi = ( x, s) -> { return(x + s); };
		String str = fi.method(100, "홍길동");
		System.out.println(str);
	}

}
