public class Peliculas  {
    private String codigo;
    private String nombre;
    private int minutos;
    private String genero;
    private int cantidad;
    private int enRenta;
    private int rentasTotal;

    public Peliculas(String codigo, String nombre, int minutos, String genero, int cantidad){
        this.codigo=codigo;
        this.nombre=nombre;
        this.minutos=minutos;
        this.genero=genero;
        this.cantidad=cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionMinutos() {
        return minutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.minutos = duracionMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getEnRenta() {
        return enRenta;
    }

    public void setEnRenta(int enRenta) {
        this.enRenta = enRenta;
    }

    public void setRentasTotal(int rentasTotal){
        this.rentasTotal=rentasTotal;
    }

    public int getRentasTotal(){
        return this.rentasTotal;
    }
}
