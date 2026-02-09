public class Principal {

    public static void main(String[] args) {

        Produto produto = new Produto("Celular", 2000);
        System.out.println("Nome do produto: " + produto.getNome());
        System.out.println("Preço do produto: " + produto.getPreco());


        produto.aplicarDesconto(15);

        System.out.println("Valor atualizado com desconto: " + produto.getPreco());

    }

}
