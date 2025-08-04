package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourcedEmployee;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Employee> list = new ArrayList<>();
		
		System.out.print("Quantidade de funcionários para cadastro: ");
		int N = sc.nextInt();
		sc.nextLine();

		for (int i = 1; i <= N; i++) {
			System.out.println();
			System.out.println("Employee #" + i + " data:");
			System.out.print("Tercerizado (s/n)? ");
			char tercerizado = sc.next().charAt(0);
			sc.nextLine();
			System.out.print("Nome: ");
			String name = sc.nextLine();
			System.out.print("Horas trabalhadas: ");
			Integer hours = sc.nextInt();
			sc.nextLine();
			System.out.print("Valor por hora: ");
			Double valuePerHour = sc.nextDouble();
			sc.nextLine();
			if (tercerizado == 's') {
				System.out.println("Despesa adicional: ");
				Double additionalCharge = sc.nextDouble();
				sc.nextLine();
				list.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
			} else {
				list.add(new Employee(name, hours, valuePerHour));
			}
			
		}
		
		System.out.println();
		System.out.println("Pagamentos:");
		for (Employee emp : list) {
		    System.out.println(emp.getName() + " - R$ " + String.format("%.2f", emp.payment()));
		}


		sc.close();
	}

}
