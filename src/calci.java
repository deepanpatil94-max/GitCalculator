import java.util.Scanner;
// GitHUB updated comment
//Git HuB Another comment

public class calci {
	public static void addition() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first digit ");
		int a = sc.nextInt();
		System.out.println("enter the second  digit ");
		int b = sc.nextInt();
		int c = a + b;
		System.out.println(c);
	}

	public static void substraction() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first digit ");
		int a = sc.nextInt();
		System.out.println("enter the second  digit ");
		int b = sc.nextInt();
		int c = a - b;
		System.out.println(c);
	}

	public static void multiplication() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first digit ");
		int a = sc.nextInt();
		System.out.println("enter the second  digit ");
		int b = sc.nextInt();
		int c = a * b;
		System.out.println(c);
	}

	public static void division() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first digit ");
		int a = sc.nextInt();
		System.out.println("enter the second  digit ");
		int b = sc.nextInt();
		int c = a / b;
		System.out.println(c);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		System.out.println("1.Addition");
		System.out.println("2.substraction");
		System.out.println("3.multiplication");
		System.out.println("4.division");
		System.out.println("enter your choice");
		choice = sc.nextInt();
		switch (choice) {
		case 1:
			addition();
			break;
		case 2:
			substraction();
			break;
		case 3:
			multiplication();
			break;
		case 4:
			division();
			break;
		default:
			System.out.println("invalid input");

		}

	}

}