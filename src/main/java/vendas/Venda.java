package vendas;

public class Venda {
	
    private String vendedor;
	private double valor;
	
	public Venda() {}
	
	public Venda(String name, double valor) {
		super();
		this.vendedor = name;
		this.valor = valor;
	}
	public String getVendedor() {
		return vendedor;
	}
	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}
	public double getValor() {
		return valor;
	}
	public void setValor(double valor) {
		this.valor = valor;
	}

	
}
