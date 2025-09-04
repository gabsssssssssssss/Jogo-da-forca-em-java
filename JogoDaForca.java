import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;

public class JogoDaForca {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 1. Lista de palavras para o jogo
        String[] palavras = {"programacao", "computador", "java", "algoritmo", "desenvolvimento"};
        
        // 2. Escolhe uma palavra aleatoriamente
        String palavraSecreta = palavras[random.nextInt(palavras.length)];
        
        // 3. Inicializa o estado do jogo
        char[] letrasAdivinhadas = new char[palavraSecreta.length()];
        Arrays.fill(letrasAdivinhadas, '_');
        
        int tentativasRestantes = 6;
        ArrayList<Character> letrasErradas = new ArrayList<>();
        
        boolean jogoGanho = false;

        System.out.println("Bem-vindo ao Jogo da Forca!");
        System.out.println("A palavra tem " + palavraSecreta.length() + " letras.");

        // 4. Laço principal do jogo
        while (tentativasRestantes > 0 && !jogoGanho) {
            System.out.println("\nPalavra: " + new String(letrasAdivinhadas));
            System.out.println("Tentativas restantes: " + tentativasRestantes);
            System.out.println("Letras erradas: " + letrasErradas);
            System.out.print("Digite uma letra: ");
            
            char palpite = scanner.next().toLowerCase().charAt(0);
            boolean letraAdivinhada = false;

            // 5. Verifica se o palpite já foi dado
            if (letrasErradas.contains(palpite) || new String(letrasAdivinhadas).indexOf(palpite) != -1) {
                System.out.println("Você já tentou essa letra. Tente outra.");
                continue;
            }

            // 6. Verifica se o palpite está na palavra secreta
            if (palavraSecreta.indexOf(palpite) != -1) {
                for (int i = 0; i < palavraSecreta.length(); i++) {
                    if (palavraSecreta.charAt(i) == palpite) {
                        letrasAdivinhadas[i] = palpite;
                        letraAdivinhada = true;
                    }
                }
                System.out.println("Boa! A letra '" + palpite + "' está na palavra.");
            } else {
                tentativasRestantes--;
                letrasErradas.add(palpite);
                System.out.println("Que pena! A letra '" + palpite + "' não está na palavra.");
            }

            // 7. Verifica se o jogo foi ganho
            if (new String(letrasAdivinhadas).indexOf('_') == -1) {
                jogoGanho = true;
            }
        }

        // 8. Fim do jogo
        System.out.println("\n--- FIM DO JOGO ---");
        if (jogoGanho) {
            System.out.println("Parabéns! Você adivinhou a palavra: " + palavraSecreta);
        } else {
            System.out.println("Você perdeu! A palavra era: " + palavraSecreta);
        }
        
        scanner.close();
    }
}