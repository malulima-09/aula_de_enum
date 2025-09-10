package aula_enum;

public class PrincipalPedido {

	public static void main(String[] args) {
		StatusPedidos pedido = StatusPedidos.AGUARDANDO_PAGAMENTO;
		System.out.println("Seu pedido está ....." + pedido);
	}

}
