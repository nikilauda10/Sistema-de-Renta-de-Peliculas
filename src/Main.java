import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int opcion=10;
        Catologo catalogo=new Catologo();
        Peliculas default1=new Peliculas("1234","interstellar",120,"scifi",10);
        Peliculas default2=new Peliculas("2345","inception",120,"scifi",2);

        catalogo.AgregarPelicula(default1);
        catalogo.AgregarPelicula(default2);
        while(opcion!=0){
            System.out.println("Elija una opcion:\n1.Agregar Pelicula al catalogo" +
                    " / 2.Eliminar pelicula del catalogo\n3.Rentar Pelicula / 4.Devolver Pelicula" +
                    "\n5.Reporte peliculas disponibles / 6.Reporte peliculas en renta\n" +
                    "7.Reporte peliculas mas rentadas/ 8.Reporte peliculas menos rentadas" +
                    " / 9.Clasificar peliculas por genero\n0.Salir");
            Scanner sc=new Scanner(System.in);
            opcion=sc.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Ingrese el codigo de la pelicula");
                    String cod=sc.next();
                    System.out.println("Ingrese el nombre de la pelicula");
                    String nombre=sc.next();
                    System.out.println("Ingrese la duracion en minutos de la pelicula");
                    int min=sc.nextInt();
                    System.out.println("Ingrese el genero de la pelicula");
                    String genero=sc.next();
                    System.out.println("Ingrese la cantidad disponible de la pelicula");
                    int cant=sc.nextInt();
                    Peliculas pel=new Peliculas(cod,nombre,min,genero,cant);
                    catalogo.AgregarPelicula(pel);
                    break;
                case 2:
                    System.out.println("Ingrese el nombre de la pelicula para eliminar");
                    String eliminar=sc.next();
                    if(catalogo.existeNombre(eliminar)){
                        catalogo.EliminarPelicula(catalogo.buscarPorNombre(eliminar));
                    }else{
                        System.out.println("Esa pelicula no esta registrada");
                    }
                    break;
                case 3:
                    System.out.println("Ingrese el nombre de la pelicula para rentar");
                    String renta=sc.next();
                    if(catalogo.existeNombre(renta)){
                        catalogo.rentar(catalogo.buscarPorNombre(renta));
                    }else{
                        System.out.println("Esa pelicula no esta registrada");
                    }
                    break;
                case 4:
                    System.out.println("Ingrese el nombre de la pelicula para devolver");
                    String devolver=sc.next();
                    if(catalogo.existeNombre(devolver)){
                        catalogo.devolver(catalogo.buscarPorNombre(devolver));
                    }else{
                        System.out.println("Esa pelicula no esta registrada");
                    }
                    break;
                case 5:
                    System.out.println("Reporte de peliculas disponibles:");
                    catalogo.disponibleRenta();
                    break;
                case 6:
                    System.out.println("Reporte de peliculas en renta:");
                    catalogo.mostrarEnRenta();
                    break;
                case 7:
                    System.out.println("Reporte de peliculas mas rentadas:");
                    catalogo.masRentado();
                    break;
                case 8:
                    System.out.println("Reporte de peliculas menos rentadas:");
                    catalogo.menosRentado();
                    break;
                case 9:
                    System.out.println("Peliculas clasificadas por genero:");
                    catalogo.clasificarGenero();
                    break;
                case 0:
                    break;
            }
        }
    }
}