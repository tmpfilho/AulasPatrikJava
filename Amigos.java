package fag;

public class Amigos {
    public static void main(String[] args) {
        // Criando um array vazio de 5 posições
        String[] amigos = new String[5];

        // Preenchendo o array com nomes
        amigos[0] = "page";
        amigos[1] = "alemao";
        amigos[2] = "petter";
        amigos[3] = "lei aurea";
        amigos[4] = "sinba";

        // Exibindo os nomes
        for (int i = 0; i < amigos.length; i++) {
            System.out.println("Amigo " + (i+1) + ": " + amigos[i]);
        }
    }
}