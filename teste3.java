public class teste3 {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        System.out.println(num2*num1);

        int resto = 20 & 2;
        System.out.println(resto);

        boolean trueOrFalse = 10 > 20;
        System.out.println("trueOrFalse "+trueOrFalse);

        int idade = 29;
        float salario = 3500F;
        boolean estarNaLei = idade >= 30 && salario >= 4612;
        boolean estarNaLei2 = idade < 30 && salario >= 3381;
        System.out.println("estarNaLei "+estarNaLei);
        System.out.println("estarNaLei2 "+estarNaLei2);

        double contaCorrente = 200;
        double contaPopança = 10000;
        float valorPs = 5000F;
        boolean playstationCompravel = contaCorrente > valorPs || contaPopança > valorPs;
        System.out.println("playstatioCompravel "+playstationCompravel);

        double bonus = 1800;
        bonus += 1000;
        System.out.println(bonus);
    }
}