public class Main{
    public static void main(String[] args) {
        System.out.println("Hello World");
        int myNum = 20;
        System.out.println(myNum);
        final int myNum1 = 15;
        System.out.println(myNum1);
        int x=1,y=2,z=3;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(x+y+z);

        int items = 50;
        float costPerItem = 9.99f;
        float totalCost = items * costPerItem;
        char currency = '$';

        System.out.println("Number of items: " + items);
        System.out.println("Cost per item: " + costPerItem + currency);
        System.out.println("Total cost = " + totalCost + currency);

        double myDouble = 9.78d;
        int myInt = (int) myDouble;
        System.out.println(myDouble);
        System.out.println(myInt);

        int maxScore = 500;
        int userScore = 423;
        float percentage = (float) userScore / maxScore * 100.0f;
        System.out.println("User percentage is " + percentage);
    }
}
//jednolinijski komentar

/*Više
linijski
komentar
 */
