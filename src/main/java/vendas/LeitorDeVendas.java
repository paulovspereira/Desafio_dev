package vendas;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.text.DecimalFormat;

public class LeitorDeVendas {

	public static void main(String[] args) {

		DecimalFormat df = new DecimalFormat("#0.00");

		double comissao1 = 0;
		double comissao2 = 0;
		double comissao3 = 0;
		double comissao4 = 0;

		try {
			ObjectMapper mapper = new ObjectMapper();

			RegistroVendas registro = mapper.readValue(new File("vendas.json"), RegistroVendas.class);

			for (Venda v : registro.getVendas()) {

				switch (v.getVendedor()) {

				case "João Silva":
					if ((v.getValor() <= 100) || (v.getValor() < 500)) {
						comissao1 = comissao1 + v.getValor() * 0.01;
					}

					else if (v.getValor() >= 500) {
						comissao1 = comissao1 + v.getValor() * 0.05;
					}

					break;

				case "Maria Souza":
					if ((v.getValor() <= 100) || (v.getValor() < 500)) {
						comissao2 = comissao2 + v.getValor() * 0.01;
					}

					else if (v.getValor() >= 500) {
						comissao2 = comissao2 + v.getValor() * 0.05;
					}

					break;

				case "Carlos Oliveira":
					if ((v.getValor() <= 100) || (v.getValor() < 500)) {
						comissao3 = comissao3 + v.getValor() * 0.01;
					}

					else if (v.getValor() >= 500) {
						comissao3 = comissao3 + v.getValor() * 0.05;
					}

					break;

				case "Ana Lima":
					if ((v.getValor() <= 100) || (v.getValor() < 500)) {
						comissao4 = comissao4 + v.getValor() * 0.01;
					}

					else if (v.getValor() >= 500) {
						comissao4 = comissao4 + v.getValor() * 0.05;
					}

					break;

				default:
					break;
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Comissoa de João Silva: " + df.format(comissao1));
		System.out.println("Comissoa de Maria Souza: " + df.format(comissao2));
		System.out.println("Comissoa de Carlos Oliveira: " + df.format(comissao3));
		System.out.println("Comissoa de Ana Lima: " + df.format(comissao4));
	}

}
