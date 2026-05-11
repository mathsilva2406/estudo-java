package exercicios;

public class exe5 {
    public static void main(String[] args) {
        double carro = 3000;
        for (int parcela = 0; parcela <= carro ; parcela++) {
            double valorparcela = carro/parcela;
            if(valorparcela >= 1000) {
                System.out.println("parcela "+parcela+" R$"+valorparcela);
            }else {
                continue;
            }
        }
    }
}
