 public class Main {
     static final int TAMANHO = 10;
     static final int AGUA = 0;
     static final int NAVIO = 3;
     static final int HABILIDADE = 5;
     static final int NAV_TAM = 3;      // tamanho dos navios
     static final int SKILL_SIZE = 5;   // tamanho fixo das habilidades
     static final int SKILL_CENTER = SKILL_SIZE / 2;

    public static void main(String[] args) {
        int[][] tabuleiro = new int[TAMANHO][TAMANHO];

        // Inicializar tabuleiro
        for (int i = 0; i < TAMANHO; i++)
            for (int j = 0; j < TAMANHO; j++)
                tabuleiro[i][j] = AGUA;

        // Posicionar navios (tamanho 3)
        posicionarHorizontal(tabuleiro, 0, 0); // horizontal
        posicionarVertical(tabuleiro, 1, 9);   // vertical
        posicionarDiagonalPrincipal(tabuleiro, 2, 2); // diagonal ↘
        posicionarDiagonalInversa(tabuleiro, 5, 7);   // diagonal ↙

        // Criar matrizes de habilidade
        int[][] cone = construirCone();
        int[][] cruz = construirCruz();
        int[][] octaedro = construirOctaedro();

        // Definir pontos de origem das habilidades
        int origemConeLinha = 0, origemConeColuna = 1;
        int origemCruzLinha = 4, origemCruzColuna = 5;
        int origemOctLinha = 6, origemOctColuna = 2;

        // Aplicar habilidades
        aplicarHabilidade(tabuleiro, cone, origemConeLinha, origemConeColuna);
        aplicarHabilidade(tabuleiro, cruz, origemCruzLinha, origemCruzColuna);
        aplicarHabilidade(tabuleiro, octaedro, origemOctLinha, origemOctColuna);

        // Exibir tabuleiro
        imprimirTabuleiro(tabuleiro);
    }

     // ----------------------
     // Posicionar navios
     // ----------------------
     static void posicionarHorizontal(int[][] t, int l, int c) {
         for (int i = 0; i < NAV_TAM; i++) t[l][c + i] = NAVIO;
     }

     static void posicionarVertical(int[][] t, int l, int c) {
         for (int i = 0; i < NAV_TAM; i++) t[l + i][c] = NAVIO;
     }

     static void posicionarDiagonalPrincipal(int[][] t, int l, int c) {
         for (int i = 0; i < NAV_TAM; i++) t[l + i][c + i] = NAVIO;
     }

     static void posicionarDiagonalInversa(int[][] t, int l, int c) {
         for (int i = 0; i < NAV_TAM; i++) t[l + i][c - i] = NAVIO;
     }

     // ----------------------
     // Construir habilidades
     // ----------------------
     static int[][] construirCone() {
         int[][] mat = new int[SKILL_SIZE][SKILL_SIZE];
         for (int i = 0; i <= SKILL_CENTER; i++) {
             for (int j = SKILL_CENTER - i; j <= SKILL_CENTER + i; j++) {
                 mat[i][j] = 1;
             }
         }
         return mat;
     }

     static int[][] construirCruz() {
         int[][] mat = new int[SKILL_SIZE][SKILL_SIZE];
         for (int i = 0; i < SKILL_SIZE; i++) {
             mat[SKILL_CENTER][i] = 1;
             mat[i][SKILL_CENTER] = 1;
         }
         return mat;
     }

     static int[][] construirOctaedro() {
         int[][] mat = new int[SKILL_SIZE][SKILL_SIZE];
         for (int i = 0; i < SKILL_SIZE; i++) {
             for (int j = 0; j < SKILL_SIZE; j++) {
                 if (Math.abs(i - SKILL_CENTER) + Math.abs(j - SKILL_CENTER) <= SKILL_CENTER) {
                     mat[i][j] = 1;
                 }
             }
         }
         return mat;
     }

     // ----------------------
     // Aplicar habilidade ao tabuleiro
     // ----------------------
     static void aplicarHabilidade(int[][] tabuleiro, int[][] skill, int origemLinha, int origemColuna) {
         for (int i = 0; i < SKILL_SIZE; i++) {
             for (int j = 0; j < SKILL_SIZE; j++) {
                 if (skill[i][j] == 1) {
                     int l = origemLinha + (i - SKILL_CENTER);
                     int c = origemColuna + (j - SKILL_CENTER);
                     if (l >= 0 && l < TAMANHO && c >= 0 && c < TAMANHO) {
                         if (tabuleiro[l][c] == AGUA) { // não sobrescrever navios
                             tabuleiro[l][c] = HABILIDADE;
                         }
                     }
                 }
             }
         }
     }

     // ----------------------
     // Imprimir tabuleiro
     // ----------------------
     static void imprimirTabuleiro(int[][] tabuleiro) {
         for (int i = 0; i < TAMANHO; i++) {
             for (int j = 0; j < TAMANHO; j++) {
                 System.out.print(tabuleiro[i][j] + " ");
             }
             System.out.println();
         }
       }
    }
