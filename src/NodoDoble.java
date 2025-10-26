public class NodoDoble<T> {
    protected T dato;
    protected NodoDoble<T> siguiente;
    protected NodoDoble<T> anterior;

    public NodoDoble(T d){
        this.dato=d;
        this.siguiente=this.anterior=null;
    }

    public NodoDoble(T d, NodoDoble<T> siguiente, NodoDoble<T> anterior){
        this.dato=d;
        this.siguiente=siguiente;
        this.anterior=anterior;
    }
}
