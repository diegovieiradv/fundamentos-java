import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;
        int totalNotas = 0;

        while (nota != -1) {
            System.out.println("avalie ou -1 sair");
            nota = leitura.nextDouble();

            if (nota != -1) {
                mediaAvaliacao += nota;
                totalNotas++;
            }
        }

        System.out.println("digite um filme");
        String filme = leitura.nextLine();
        System.out.println(filme);

        System.out.println("digite o ano do filme");
        int ano = leitura.nextInt();
        System.out.println(ano);

        for (int i = 0; i < 3; i++) {
            System.out.println("diga sua avaliação para filme");
            nota = leitura.nextDouble();
            mediaAvaliacao += nota;

            System.out.println("media de avaliações " + mediaAvaliacao/3);

        }


    }
}
