import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Busqueda {

    private LeerCSVConOpenCSV grafo;

    public Busqueda(){
        grafo = new LeerCSVConOpenCSV();
    }

    //Metodo del algoritmo de busqueda a profundidad
    public void DFS(int raiz, int objetivo){
        boolean salir = true;
        Pila<Integer> pila = new Pila<>(); //Se crea la pila
        ArrayList<Integer> visitados = new ArrayList<>(); //Se crea la lista de visitados (closed)
        pila.push(raiz);

        //Mostrar contenido de la pila y de la lista de visitados (closed) al inicio


        while(!pila.pilaVacia() && salir){
            //Mostrar contenido de la pila y de la lista de visitados (closed)
            pila.contenidoPila();
            mostrarVisitados(visitados);

            int nodo = pila.pop();

            visitados.add(nodo);
            if(nodo==objetivo){
                salir=false;
            }
            ArrayList<Integer> hijos = grafo.getHijos(nodo);
            // Se meten en orden de menor a mayor
            for (int i = 0; i <=hijos.size()-1; i++){
                pila.push(hijos.get(i));
            }

            /*if(!visitados.contains(nodo)){
                visitados.add(nodo);
                if(nodo==objetivo){
                    salir=false;
                }
                ArrayList<Integer> hijos = grafo.getHijos(nodo);
                // Se meten en orden de menor a mayor
                for (int i = 0; i <=hijos.size()-1; i++){
                    pila.push(hijos.get(i));
                }
            }*/
        }
        pila.contenidoPila();
        mostrarVisitados(visitados);
    }

    //Metodo del algoritmo de busqueda anchura
    public void BFS(int raiz, int objetivo){
        boolean salir = true;
        Queue<Integer> cola = new LinkedList<>(); //Se crea la cola
        ArrayList visitados = new ArrayList<>(); //Se crea la lista de visitados (closed)
        cola.add(raiz);

        while(!cola.isEmpty() && salir){
            //Mostrar contenido de la cola y de la lista de visitados (closed) al inicio
            mostrarFIFO(cola);
            mostrarVisitados(visitados);
            int nodo = cola.poll();

            if(!visitados.contains(nodo)){
                visitados.add(nodo);
                if(nodo==objetivo){
                    salir=false;
                }

                ArrayList<Integer> hijos = grafo.getHijos(nodo);
                // Se meten en orden de menor a mayor
                for (int i = hijos.size()-1; i >=0; i--){
                    // Solo encolamos si no está visitado ni ya en cola
                    if (!visitados.contains(hijos) && !cola.contains(hijos)) {
                        cola.add(hijos.get(i));
                    }
                }
                /*for (int hijo : hijos) {
                    // Solo encolamos si no está visitado ni ya en cola
                    if (!visitados.contains(hijo) && !cola.contains(hijo)) {
                        cola.add(hijo);
                    }
                }*/
            }
        }
        mostrarFIFO(cola);
        mostrarVisitados(visitados);
    }

    public void mostrarVisitados(ArrayList<Integer> visitados){
        System.out.print("Visitados = [");
        for(int i=0; i<visitados.size(); i++){
            System.out.print(visitados.get(i)+",");
        }
        System.out.println("]");
        System.out.println();
    }

    public void mostrarFIFO(Queue cola){
        if(cola.isEmpty()){
            System.out.println("| |");
        } else {
            for (Object elem : cola) {
                System.out.print("|"+elem+"|");
                System.out.println();
            }
        }
        System.out.println("FIFO");
    }
}
