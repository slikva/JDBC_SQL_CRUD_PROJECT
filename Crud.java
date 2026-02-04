import java.util.Scanner;

public class Crud {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			Crud_Operations crud = new Crud_Operations();
			int ch;
			do {
				System.out.println(
						"1.Display Products \n 2.Insert Products \n 3.Delete Product \n 4.Update Price \n 5.Update Quantity \n 6.Update Price & Quantity \n 7.Exit \n Enter [1-7] to do operation");
				ch = sc.nextInt();
	
				switch (ch) {
				case 1:
					crud.display_Records();
					break;
	
				case 2:
					System.out.println("Enter pname:");
					String pname = sc.next();
					System.out.println("Enter price:");
					float price = sc.nextFloat();
					System.out.println("Enter Quantity");
					int quantity = sc.nextInt();
	
					int insert = crud.insert_Records(pname, price, quantity);
					System.out.println("New Record Inserted" + insert);
					break;
	
				case 3:
					System.out.println("Enter pcode:");
					int pcode = sc.nextInt();
	
					int del = crud.delete_Record(pcode);
					System.out.println("Record Deleted" + del);
					break;
	
				case 4:
					System.out.println("Enter pcode:");
					int pcode1 = sc.nextInt();
					System.out.println("Enter Price");
					float price1 = sc.nextFloat();
	
					int upp = crud.update_Records(pcode1, price1);
					System.out.println("Price Updates" + upp);
					break;
	
				case 5:
					System.out.println("Enter pcode:");
					int pcode2 = sc.nextInt();
					System.out.println("Enter Price");
					int quantity1 = sc.nextInt();
	
					int upq = crud.update_Records(pcode2, quantity1);
					System.out.println("Price Updates" + upq);
					break;
	
				case 6:
					System.out.println("Enter pcode:");
					int pcode3 = sc.nextInt();
					System.out.println("Enter Price");
					float price2 = sc.nextFloat();
					System.out.println("Enter Price");
					int quantity2 = sc.nextInt();
	
					int uppq = crud.update_Records(pcode3, price2, quantity2);
					System.out.println("Price Updates" + uppq);
					break;
					
				case 7:
                    System.out.println("Exiting application...");
                    break;
	
				default:
					System.out.println("Enter correct Number");

				}
			}while (ch!=7);

		} catch (Exception e) {
			System.out.println(e);
		}
		sc.close();
	}

}
