import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class MainBakmieFeTe {

	Scanner scan = new Scanner(System.in);
	ArrayList<BakmieFeTe> arrBakmieFeTe = new ArrayList<>();
	Random rand = new Random();

	public String generateId() {
		String starting = "BI";
		String randomNumber = String.format("%03d", rand.nextInt(1000));
		String result = starting + randomNumber;
		return result;
	}

	void printMenu() {
		System.out.println("Bakmi eFeTe");
		System.out.println("===========");
		System.out.println("1. Order Menu");
		System.out.println("2. View Order history");
		System.out.println("3. Exit");
		System.out.print(">> ");
	}

	void order() {

		String orderId = generateId();

		String costumerName;
		while (true) {
			System.out.print("Input costumer name : ");
			costumerName = scan.nextLine();
			if (costumerName.length() > 5) {
				break;
			}
		}

		String foodName;
		while (true) {
			System.out.print("Input food name [Bakmi Keriting or Bakmi Lebar] : ");
			foodName = scan.nextLine();
			if (foodName.equalsIgnoreCase("Bakmi Keriting")) {
				break;
			} else if (foodName.equalsIgnoreCase("Bakmi Lebar")) {
				break;
			}
		}

		int foodPrice;
		while (true) {
			System.out.print("Input food Price : ");
			foodPrice = scan.nextInt();
			scan.nextLine();
			if (foodPrice > 10000) {
				break;
			}
		}

		int quantity;
		while (true) {
			System.out.print("Input quantity : ");
			quantity = scan.nextInt();
			scan.nextLine();
			if (quantity > 0) {
				break;
			}
		}

		String paymentMethod;
		double point;
		while (true) {
			System.out.println("Input payment Method : ");
			paymentMethod = scan.nextLine();
			if (paymentMethod.equals("Cash")) {
				point = (double) 0 / 100;
				break;
			} else if (paymentMethod.equals("Transfer")) {
				point = (double) 5 / 100;
				break;
			} else if (paymentMethod.equals("QRIS")) {
				point = (double) 10 / 100;
				break;
			}
		}

		double totalDiscount = costumerName.length() + point;
		double totalPrice = (foodPrice * quantity) - ((foodPrice * quantity) * (totalDiscount / 100));

		System.out.println(orderId);
		System.out.println(costumerName);
		System.out.println(foodName);
		System.out.println(foodPrice);
		System.out.println(quantity);
		System.out.println(totalDiscount);
		System.out.println(totalPrice);
		System.out.println(paymentMethod);

		int money;
		double change;
		while (true) {
			System.out.print("Input money : ");
			money = scan.nextInt();
			scan.nextLine();
			if (money >= totalPrice) {
				change = money - totalPrice;
				System.out.println("Change : " + change);
				System.out.println(" ");
				System.out.println("Thank You for your purchase :)");
				break;
			}
		}
		BakmieFeTe bakmiefete = new BakmieFeTe(orderId, costumerName, foodName, quantity, paymentMethod, totalPrice);
		arrBakmieFeTe.add(bakmiefete);
	}

	void view() {
		if (arrBakmieFeTe.isEmpty()) {
			System.out.println("There is no order history");
			System.out.println("Press Enter to continue...");
		} else {
			for (int i = 0; i < arrBakmieFeTe.size(); i++) {
				System.out.println(arrBakmieFeTe.get(i).orderId);
				System.out.println(arrBakmieFeTe.get(i).costumerName);
				System.out.println(arrBakmieFeTe.get(i).foodName);
				System.out.println(arrBakmieFeTe.get(i).quantity);
				System.out.println(arrBakmieFeTe.get(i).paymentMethod);
				System.out.println(arrBakmieFeTe.get(i).totalPrice);
				System.out.println("press enter to continue... ");
			}
		}
	}

	void exit() {
		System.out.println("Nyam nyam nyam :)");
	}

	public MainBakmieFeTe() {
		while (true) {
			printMenu();
			int choose = scan.nextInt();
			scan.nextLine();
			if (choose == 1) {
				order();
			} else if (choose == 2) {
				view();
			} else if (choose == 3) {
				exit();
				break;
			}

		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MainBakmieFeTe();
	}

}
