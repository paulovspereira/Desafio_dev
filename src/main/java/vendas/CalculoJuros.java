package vendas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class CalculoJuros {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Digite o valor original: ");
		double valor = sc.nextDouble();

		sc.nextLine();

		System.out.print("Data de vencimento (dd/MM/yyyy): ");
		String dataStr = sc.nextLine();

		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate vencimento = LocalDate.parse(dataStr, formato);
		LocalDate hoje = LocalDate.now();

		long diasAtraso = ChronoUnit.DAYS.between(vencimento, hoje);

		if (diasAtraso <= 0) {
			System.out.println("\nNão há atraso. Sem juros.");
			return;
		}

		double jurosDia = 0.025; // 2,5% ao dia
		double juros = valor * jurosDia * diasAtraso;
		double total = valor + juros;

		System.out.println("\nCálculo de Juros");
		System.out.println("Dias de atraso: " + diasAtraso);
		System.out.printf("Juros gerados: R$ %.2f%n", juros);
		System.out.printf("Valor final: R$ %.2f%n", total);
	}

}
