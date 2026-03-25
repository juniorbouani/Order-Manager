package aplicattion;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;
import java.text.ParseException;
import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class OrderManager {

	public static void main(String[] args) throws ParseException {

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter client data: ");
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.next();
		System.out.print("Birth Date (dd/MM/yyyy): ");
		Date birth = sdf.parse(sc.next());
		
		Client client = new Client(name, email, birth);
		
		System.out.println("Enter order data: ");
		System.out.printf("Status: ");
		String statusString = sc.next();
		
		OrderStatus status = OrderStatus.valueOf(statusString);
		
		Order order = new Order(new Date(), status, client);
		
		
		System.out.print("How many items to this order? ");
		int n = sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			System.out.printf("Enter #%d item data: \n", i);
			sc.nextLine();
			System.out.print("Product name: ");
			String nameProduct = sc.next();
			System.out.print("Product price: ");
			double price = sc.nextDouble();
			System.out.print("Product Quantity: ");
			int quantity = sc.nextInt();
			Product product = new Product(nameProduct, price);
			OrderItem item = new OrderItem(quantity, price);
			item.setProduct(product);
			order.addItem(item);
			
		}
		
		System.out.println(order);
		
		

	}

}
