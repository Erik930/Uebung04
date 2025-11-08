package h3;

public class H3_main {

	public static void main(String [] args) {
		
		float celsiusFloat = 14.2f;
		float fahrenheitFloat = 199.87f;
		double celsiusDouble = 14.2;
		double fahrenheitDouble = 199.87;
		
		float ctff = (celsiusFloat * 9/5 + 32);
		double ctfd = (celsiusDouble * 9/5 + 32);
		float ftcf = (fahrenheitFloat - 32) / 1.8f;
		double ftcd = (fahrenheitDouble - 32) / 1.8;
		
		System.out.println(+ctfd);
		System.out.println(+ctff);
		System.out.println(+ftcf);
		System.out.println(+ftcd);
	}
}
