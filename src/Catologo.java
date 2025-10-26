public class Catologo  {
    private ListaDoble<Peliculas>catalogo;
    private ListaDoble<Peliculas>renta;

    public Catologo(){
        this.catalogo=new ListaDoble<>();
        this.renta=new ListaDoble<>();
    }
    public void AgregarPelicula(Peliculas pelicula){
        if(catalogo.existe(pelicula)){
            System.out.println("La película ya esta en el catálogo");
        }
        else{
            catalogo.insertarFinal(pelicula);
        }
    }

    public void EliminarPelicula(Peliculas pelicula){
        if(catalogo.existe(pelicula)){
            catalogo.eliminar(pelicula);
        }
        else{
            System.out.println("La película no se encuentra en el catálogo");
        }
    }

    public void mostrarCatalogo(){
        catalogo.mostrarPeliculas();
    }

    public void mostrarEnRenta(){
        renta.mostrarPeliculas();
    }

    public void rentar(Peliculas pelicula){
        if (pelicula.getCantidad()==0){
            System.out.println("La película no esta disponible para rentar");
        } else {
            int cantidad=pelicula.getCantidad();cantidad --;
            pelicula.setCantidad(cantidad);
            int rentas=pelicula.getRentasTotal(); rentas++;
            int enRenta=pelicula.getEnRenta(); enRenta++;
            pelicula.setEnRenta(enRenta);
            if(!renta.existe(pelicula)){
                renta.insertarFinal(pelicula);
            }
            pelicula.setRentasTotal(rentas);
        }
    }

    public void devolver(Peliculas pelicula){
        if(!renta.existe(pelicula)){
            System.out.println("No hay películas por devolver");
        } else{
            int cantidad=pelicula.getCantidad(); cantidad++;
            int enRenta=pelicula.getEnRenta();
            if(enRenta==1){
                renta.eliminar(pelicula);
            }
            enRenta--;
            pelicula.setEnRenta(enRenta);
            pelicula.setCantidad(cantidad);
        }
    }

    public void disponibleRenta(){
        catalogo.disponibleaRenta();
    }

    public void masRentado(){
        ListaDoble<Peliculas>OG=catalogo;
        ListaDoble <Peliculas>masRentado=new ListaDoble<>();
        //masRentado=catalogo;
        masRentado=catalogo.duplicarLista(catalogo.buscarNodo());
        NodoDoble<Peliculas>rec1= masRentado.buscarNodo();
        int maxValor=0;
        while(rec1!=null){
            if((rec1.dato.getRentasTotal())>maxValor){
                maxValor=rec1.dato.getRentasTotal();
            }
            if(rec1.dato.getRentasTotal()==0){
                masRentado.eliminar(rec1.dato);
            }
            rec1=rec1.siguiente;
        }
        for(int i=maxValor;i>0;i--){
            NodoDoble<Peliculas>actual=masRentado.buscarNodo();
            while(actual!=null){
                if(actual.dato.getRentasTotal()==i){
                    masRentado.insertarInicio(actual.dato);
                    actual.anterior.siguiente=actual.siguiente;
                    if(actual.siguiente==null){
                        masRentado.setTail(actual);
                    }else{
                        actual.siguiente.anterior=actual.anterior;
                    }
                }
                actual=actual.siguiente;
            }
        }
        masRentado.mostrarPeliculas2(masRentado.buscarNodo());
        catalogo=OG;
    }

    public void menosRentado(){
        ListaDoble <Peliculas>menosRentado=new ListaDoble<>();
        menosRentado=catalogo.duplicarLista(catalogo.buscarNodo());
        NodoDoble<Peliculas>rec1= menosRentado.buscarNodo();
        int maxValor=0;
        while(rec1!=null){
            if((rec1.dato.getRentasTotal())>maxValor){
                maxValor=rec1.dato.getRentasTotal();
            }
            rec1=rec1.siguiente;
        }
        for(int i=maxValor;i>=0;i--){
            NodoDoble<Peliculas>actual=menosRentado.buscarNodo();
            while(actual!=null){
                if(actual.dato.getRentasTotal()==i){
                    menosRentado.insertarInicio(actual.dato);
                    actual.anterior.siguiente=actual.siguiente;
                    if(actual.siguiente==null){

                    }else{
                        actual.siguiente.anterior=actual.anterior;}
                }
                actual=actual.siguiente;
            }
        }
        menosRentado.menosRentado();
    }

    public void clasificarGenero() {
        ListaDoble<Peliculas> genero = new ListaDoble<>();
        genero = catalogo.duplicarLista(catalogo.buscarNodo());
        NodoDoble<Peliculas> actual = genero.buscarNodo();
        while (actual != null) {
            if(actual.anterior!=null){
                if(actual.anterior.dato.getGenero().equals(actual.dato.getGenero())){

                }else{
                    System.out.println("Genero: "+actual.dato.getGenero()+" - Peliculas: ");
                }
            } else{
                System.out.println("Genero: "+actual.dato.getGenero()+" - Peliculas: ");
            }
            int i=0;
            NodoDoble<Peliculas> actual2 = genero.buscarNodo();
            while (actual2 != null) {
                if(actual2.dato.getGenero().equals(actual.dato.getGenero())){
                    i++;
                    System.out.print(i+". "+actual2.dato.getNombre()+", ");
                }
                actual2=actual2.siguiente;
            }
            System.out.println();
            while(actual.siguiente!=null){
                if(actual.siguiente.dato.getGenero().equals(actual.dato.getGenero())){
                    actual=actual.siguiente;
                }else{
                    actual=actual.siguiente;
                    break;
                }
            }
            if(actual.siguiente==null){
                actual=actual.siguiente;
            }
        }
    }

    public boolean existeNombre(String nombre){
        return catalogo.existeNombre(nombre);
    }

    public Peliculas buscarPorNombre(String nombre){
        return catalogo.buscarPelicula(nombre);
    }
}
