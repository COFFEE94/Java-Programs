//multi dimensional array

public class array {
    public static void main(String[] args) {
        int[][] x = {{10, 20, 30, 40}, {1, 2, 3, 4, 5}};

        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                System.out.print(x[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}
