public class teste11 {
    public static void main(String[] args) {
                double valortotal = 3000;
        for (int parcela = (int) valortotal; parcela >= 1; parcela--) {
            double valorparcela = valortotal / parcela;
            if(valorparcela < 100){
                continue;
            }
            System.out.println("parcela "  + parcela + " R$" + valorparcela);
        }
    }
}
