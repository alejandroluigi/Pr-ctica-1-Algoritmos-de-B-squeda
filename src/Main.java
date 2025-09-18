import java.util.Scanner;

public class Main {

    private LeerCSVConOpenCSV archivo;
    private String ruta;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Busqueda busqueda = new Busqueda();

        System.out.println("Elige el algoritmo de busqueda que se desea usar: ");
        System.out.println("1) BFS ");
        System.out.println("2) DFS ");
        int algoritmo = sc.nextInt();

        switch (algoritmo){
            case 1:
                busqueda.BFS(1,6);
                break;
            case 2:
                busqueda.DFS(1,6);
                break;
            default:
                System.out.println("Error, introduce las 2 opciones, por favor ");
        }
    }
}