//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Esse é o Screen Match!");

        System.out.println("\nFilme: Top Gun: Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de Lançamento: " + anoDeLancamento);
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;

        double media = (9.8 + 6.3 + 8.0)/3;
        System.out.println(media);

        int classificacao = (int) (media /2);
        System.out.println(classificacao);

        String sinopse = "Filme com Galã dos anos 80";
        System.out.println(sinopse);



        int num = 5;
        int resultado = ++num;
        System.out.println(num);
        System.out.println(resultado);

        double temperaturaEmCelcius = 30.4;
        double temperaturaEmFahreinheit = (temperaturaEmCelcius * 1.8) + 32;

        String mensagem = String.format("A temperatura de %f Celsius é equivalente a %f Fahrenheit", temperaturaEmCelcius, temperaturaEmFahreinheit);
        System.out.println(mensagem);

        int temperaturaEmFahrenheitInteira = (int) temperaturaEmFahreinheit;
        System.out.println("A temperatura inteira é " + temperaturaEmFahrenheitInteira);
    }
}