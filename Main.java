public class Main {
    public static void main(String[] args) 
	{
		//Стартовые величины
		double x = 2;
		
        double y = 2;

        double a = 2;
		
        double b = 2;
		
        double c = 2;

		//Вычисление
        double resultA = (x - y) * a;
		
        double resultB = (x - y) * b;
		
        double resultC = Math.max(x, y) + c;


		//Вывод в консоль
        System.out.println("Block A = " + resultA);
		
        System.out.println("Block B = " + resultB);
		
        System.out.println("Block C = " + resultC);
    }
}