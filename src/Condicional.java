public class Condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2021;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";

        if (anoDeLancamento >= 2022){
            System.out.println("Os clientes estão curtindo");
        } else {
            System.out.println("Filme retrô");
        }
        if (incluidoNoPlano == true || tipoPlano.equals("plus")){
        System.out.println("filme liberado");
    } else {
            System.out.println("precisa pagar");
        }
    }
}
