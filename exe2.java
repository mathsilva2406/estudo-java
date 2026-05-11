package exercicios;

public class exe2 {
    public static void main(String[] args) {
        double salario = 45000;
        double faixa1 = 9.70 / 100;
        double faixa2 = 37.35 / 100;
        double faixa3 = 49.50 / 100;
        double imposto;

        if(salario <= 34712) {
            salario = salario * faixa1;
        }else if(salario >= 34713 && salario <= 68587) {
            salario = salario * faixa2;
        }else{
            salario = salario * faixa3;
        }

        System.out.println(salario);

    }
}
