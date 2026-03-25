package aula_rafaela;

import java.util.Scanner;

public class Aula_rafaela {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contadordevogais = 0;

        System.out.println("digite um a palavra : ");
        String texto = scanner.nextLine();

        for (int i = 0; i < texto.length(); i++) {
            char c = Character.toLowerCase(texto.charAt(i));

            if (c == 'a'
                    || c == 'e'
                    || c == 'i'
                    || c == 'o'
                    || c == 'e'
                    || c == 'u') 

                contadordevogais++;

            
        }

        System.out.println("Numero de vogais : " + contadordevogais);

    }
}
