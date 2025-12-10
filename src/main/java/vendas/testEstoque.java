package vendas;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import com.fasterxml.jackson.databind.ObjectMapper;

public class testEstoque {

	public static void main(String[] args) {

		int novoEstoque = 0;

		ObjectMapper mapper = new ObjectMapper();

		try {
			RegistroEstoque registro = mapper.readValue(new File("estoque.json"), RegistroEstoque.class);

			Scanner sc = new Scanner(System.in);

			System.out.print("Digite o código do produto: ");
			int codigo = sc.nextInt();

			for (Estoque estoque : registro.getEstoque()) {

				if (estoque.getCodigoProduto() == codigo) {

					sc.nextLine();

					System.out.print("Digite a quantidade: ");
					int qtd = sc.nextInt();

					novoEstoque += estoque.getEstoque() + qtd;

					estoque.setEstoque(novoEstoque);

					System.out.println("Quatidade de estoque: " + estoque.getEstoque());
					System.exit(0);
				}
			}

			sc.nextLine();

			System.out.print("Digite a descrição do produto: ");
			String descricao = sc.nextLine();

			for (Estoque estoque : registro.getEstoque()) {
				if (estoque.getDescricaoProduto().equals(descricao)) {

					System.out.print("Digite a quantidade: ");
					int qtd = sc.nextInt();

					novoEstoque += estoque.getEstoque() + qtd;

					estoque.setEstoque(novoEstoque);

					System.out.println("Quatidade de estoque: " + estoque.getEstoque());
					System.exit(0);
				}
			}

			System.out.println("Termino do programa. Não foi encontrado o registro");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
