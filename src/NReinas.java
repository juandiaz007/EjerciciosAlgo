public class NReinas {
    private int[] tablero; // tablero[fila] = columna
    private int tamaño;

    public NReinas(int n) {
        this.tamaño = n;
        this.tablero = new int[n];
    }

    public void resolver() {
        backtracking(0);
    }

    private void backtracking(int fila) {
        if (fila == tamaño) {
            imprimirTablero();
            return;
        }

        for (int col = 0; col < tamaño; col++) {
            if (esSeguro(fila, col)) {
                tablero[fila] = col;
                backtracking(fila + 1);
                // No se necesita "deshacer" explícitamente en este enfoque de vector
            }
        }
    }

    private boolean esSeguro(int fila, int col) {
        for (int i = 0; i < fila; i++) {
            int colAnterior = tablero[i];
            // Verificar columna y diagonales
            if (colAnterior == col || Math.abs(colAnterior - col) == Math.abs(i - fila)) {
                return false;
            }
        }
        return true;
    }

    private void imprimirTablero() {
        System.out.println("Solución:");
        for (int i = 0; i < tamaño; i++) {
            for (int j = 0; j < tamaño; j++) {
                System.out.print(tablero[i] == j ? "Q " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        NReinas juego = new NReinas(4); // 4 reinas
        juego.resolver();
    }
}
