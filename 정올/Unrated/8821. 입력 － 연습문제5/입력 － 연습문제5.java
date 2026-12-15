public class Main {
	public static void main(String[] args) {

		double x = 1.234;
		double y=10.3459;

		System.out.println("Width of 7 and 4 decimal places");
		System.out.printf("x = %7.4f\n",x);
		System.out.printf("y = %7.4f\n",y);
		System.out.println();

		System.out.println("2 decimal places (rounded)");
		System.out.printf("x = %.2f\n",x);
		System.out.printf("y = %.2f\n",y);
	}
}