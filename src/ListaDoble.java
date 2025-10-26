public class ListaDoble<T> {
    protected int size;
    protected NodoDoble<T> head;
    protected NodoDoble<T> tail;

    public ListaDoble(){
        this.head=null;
        this.tail=null;
        size=0;
    }

    public void insertarInicio(T elemento){
        NodoDoble<T> nuevo = new NodoDoble<>(elemento);
        if (head == null) {
            head = tail=nuevo;
        } else {
            nuevo.siguiente = head;
            head.anterior = nuevo;
            head = nuevo;
        }
        size++;
    }

    public void insertarFinal(T elemento){
        NodoDoble<T> nuevo = new NodoDoble<>(elemento);
        if (head == null) {
            head = tail=nuevo;
        } else{
            tail.siguiente=nuevo;
            nuevo.anterior = tail;
            tail = nuevo;
        }
        size++;
    }

    public void mostrar(){
        NodoDoble<T>actual=head;
        while(actual!=null){
            System.out.print("<-"+actual.dato+"->");
            actual=actual.siguiente;
        }
        System.out.println("null");
    }

    public void mostrarPeliculas(){
        NodoDoble<Peliculas>actual= (NodoDoble<Peliculas>) head;
        int i=0;
        while(actual!=null){
            i++;
            System.out.print(i+". "+actual.dato.getNombre()+", ");
            actual=actual.siguiente;
        }
    }

    public void mostrarPeliculas2(NodoDoble<Peliculas>actual){
        if(actual==null){
            return;
        }
        mostrarPeliculas2(actual.siguiente);
        System.out.print(actual.dato.getNombre()+" ("
                +actual.dato.getRentasTotal()+" Rentas totales), ");
    }

    public void menosRentado(){
        NodoDoble<Peliculas>actual= (NodoDoble<Peliculas>) head;
        int i=0;
        while(actual!=null){
            i++;
            System.out.print(actual.dato.getNombre()+" ("
                    +actual.dato.getRentasTotal()+" Rentas totales), ");
            actual=actual.siguiente;
        }
    }


    public void disponibleaRenta(){
        NodoDoble<Peliculas>actual= (NodoDoble<Peliculas>) head;
        int i=0;
        while(actual!=null){
            if(actual.dato.getCantidad()!=0){
                i++;
                System.out.println(i+". "+actual.dato.getNombre()+", (Cantidad Disponible:"+actual.dato.getCantidad()
                +", Genero:"+actual.dato.getGenero()+", Codigo:"+actual.dato.getCodigo()
                        +", Duracion:"+actual.dato.getDuracionMinutos());
            }
            actual=actual.siguiente;
        }
    }

    public void insertarAntesDeElemento(T elemento,T nuevo){
        NodoDoble<T> actual = head;
        while(actual!=null){
            if(actual.siguiente.dato.equals(elemento)){
                NodoDoble<T>antes=new NodoDoble<>(nuevo,actual.siguiente,actual);
                actual.siguiente.anterior=antes;
                actual.siguiente=antes;
                size++;
                return;
            }
            actual=actual.siguiente;
        }
    }

    public void insertarDespuesDeElemento(T elemento, T nuevo){
        NodoDoble<T>actual=head;
        while(actual!=null){
            if(actual.dato.equals(elemento)){
                NodoDoble<T>despues=new NodoDoble<>(nuevo,actual.siguiente,actual);
                if(actual.siguiente==null){
                    tail=despues;
                }
                actual.siguiente.anterior=despues;
                actual.siguiente=despues;
                size++;
                return;
            }
            actual=actual.siguiente;
        }
    }

    public void reordenar(){
        NodoDoble<T>rec1=head;
        int maxValor=0;
        while(rec1!=null){
            if(Integer.parseInt(String.valueOf(rec1.dato))>maxValor){
                maxValor=Integer.parseInt(String.valueOf(rec1.dato));
            }
            rec1=rec1.siguiente;
        }
        for(int i=maxValor;i>0;i--){
            NodoDoble<T>actual=head;
            while(actual!=null){
                if(Integer.parseInt(String.valueOf(actual.dato))==i){
                    insertarInicio(actual.dato);
                    actual.anterior.siguiente=actual.siguiente;
                    if(actual.siguiente==null){

                    }else{
                    actual.siguiente.anterior=actual.anterior;}
                }
                actual=actual.siguiente;
            }
        }
        mostrar();
    }

    public void buscar(T elemento){
        NodoDoble<T> actual = head;
        for (int i=0; i<size;i++){
            if(actual.dato.equals(elemento)){
                System.out.println(actual.dato + " Esta en la posicion "+i);
                return;
            }
            actual=actual.siguiente;
        }
        System.out.println("Elemento no encontrado");
    }

    public boolean existe(T elemento){
        NodoDoble<T> actual = head;
        if(size!=0){
            for (int i=0; i<size;i++){
                if(actual.dato.equals(elemento)){
                    return true;
                }
                actual=actual.siguiente;
            }
        }
    return false;
    }

    public boolean existeNombre(String elemento){
        NodoDoble<Peliculas> actual = (NodoDoble<Peliculas>) head;
        if(size!=0){
            for (int i=0; i<size;i++){
                if(actual.dato.getNombre().equals(elemento)){
                    return true;
                }
                actual=actual.siguiente;
            }
        }
        return false;
    }

    public Peliculas buscarPelicula(String elemento){
        NodoDoble<Peliculas> actual = (NodoDoble<Peliculas>) head;
        if(size!=0){
            for (int i=0; i<size;i++){
                if(actual.dato.getNombre().equals(elemento)){
                    return actual.dato;
                }
                actual=actual.siguiente;
            }
        }
        return null;
    }

    public boolean existeGenero(String elemento){
        NodoDoble<Peliculas> actual = (NodoDoble<Peliculas>) head;
        if(size!=0){
            for (int i=0; i<size;i++){
                if(actual.dato.getGenero().equals(elemento)){
                    return true;
                }
                actual=actual.siguiente;
            }
        }
        return false;
    }

    public void eliminar(T elemento){
        NodoDoble<T> actual = head;
        while (actual != null) {
            if(actual.dato.equals(elemento)){
                size--;
                if(actual.anterior==null&&actual.siguiente==null){
                    actual=head=tail=null;
                    return;
                }
                else if(actual.anterior==null){
                    actual.siguiente.anterior=actual.anterior;
                    head=actual.siguiente;
                }
                else if(actual.siguiente==null){
                    actual.anterior.siguiente=actual.siguiente;
                    tail=actual.anterior;
                }
                else{
                    actual.anterior.siguiente=actual.siguiente;
                    actual.siguiente.anterior=actual.anterior;
                }
            }
            actual = actual.siguiente;
        }
    }

    public NodoDoble<Peliculas>buscarNodo(){
        NodoDoble<T> actual = head;
        return (NodoDoble<Peliculas>) actual;
    }

    public void setTail (NodoDoble<T> tail){
        this.tail=tail;
    }

    public ListaDoble<T> duplicarLista(NodoDoble<T>og){
        ListaDoble<T>nuevo=new ListaDoble<>();
        while(og!=null){
            NodoDoble<T>nodo=new NodoDoble(og.dato);
            nuevo.insertarFinal(nodo.dato);
            og=og.siguiente;
        }
        return nuevo;
    }
}
