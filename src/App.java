public class App {
    public static void main(String[] args) {

        ArrayList<String> lista = new ArrayList<>();

        System.out.println("AGREGAR ELEMENTOS");

        lista.agregarElemento("A");
        lista.agregarFinal("B");
        lista.agregarInicio("Inicio");
        lista.agregarPosicion("Medio", 1);

        for (String elemento : lista) {
            System.out.println(elemento);
        }

        System.out.println("Numero de elementos: " + lista.numElementos());

        System.out.println("\nCONSULTAR:");
        System.out.println("Elemento en posicion 0: " + lista.consultar(0));
        System.out.println("Elemento en posicion 2: " + lista.consultar(2));

        System.out.println("\nELIMINAR:");
        System.out.println("Eliminado inicio: " + lista.eliminarElementoInicio());
        System.out.println("Eliminado final: " + lista.eliminarElementoFinal());
        System.out.println("Eliminado posicion 0: " + lista.eliminarElementoPosicion(0));
        System.out.println("Eliminado normal: " + lista.eliminarElemento());

        System.out.println("\nLista vacia: " + lista.esVacia());

        System.out.println("\nLIMPIAR LISTA");
        lista.agregarFinal("Uno");
        lista.agregarFinal("Dos");
        lista.limpiarLista();

        System.out.println("Lista vacia despues de limpiar: " + lista.esVacia());
        System.out.println("Numero de elementos: " + lista.numElementos());
    }
}