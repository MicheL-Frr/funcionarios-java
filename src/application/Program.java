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
		
		System.out.println("Quantidade de funcionários para cadastro:");
		int N = sc.nextInt();
		sc.nextLine();

		for (int i = 1; i <= N; i++) {
			System.out.println("Employee #" + i + "data:");
			System.out.println("Funcionário tercerizado? (sim/nao)");
			String tercerizado = sc.nextLine();
			System.out.println("Qual nome do funcionário?");
			String name = sc.nextLine();
			System.out.println("Quantas horas de trabalho?");
			Integer hours = sc.nextInt();
			sc.nextLine();
			System.out.println("Qual valor por hora?");
			Double valuePerHour = sc.nextDouble();
			sc.nextLine();
			Employee emp;
			if (tercerizado.equals("sim")) {
				System.out.println("Digite a despesa adicional");
				Double additionalCharge = sc.nextDouble();
				sc.nextLine();
				emp = new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge);
			} else {
				emp = new Employee(name, hours, valuePerHour);
			}
			list.add(emp);
		}
		
		System.out.println();
		System.out.println("Pagamentos:");
		for (Employee emp : list) {
		    System.out.println(emp.getName() + " - R$ " + String.format("%.2f", emp.payment()));
		}


		sc.close();
	}

}
