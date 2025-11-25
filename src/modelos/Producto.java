package modelos;

public class Producto {
    //atributos
    private int codigo;
    private String nombre;
    private Categoria categoria;
    private double precio;
    private int stock;
    private String caracteristicasEco;

    //constructor
    public Producto(int codigo, String nombre,
                    Categoria categoria, double precio, int stock, String caracteristicasEco ){
    this.codigo=codigo;
    this.nombre=nombre;
    this.categoria=categoria;
    this.precio=precio;
    this.stock=stock;
    this.caracteristicasEco=caracteristicasEco;
}
//Getters y Setters
public int getCodigo() {return codigo;}
public void setCodigo(int codigo){this.codigo=codigo;}

public String getNombre(){return nombre;}
public void setNombre(String nombre){this.nombre=nombre;}

public double getCategoria(){return categoria;}
public void setCategoria(Categoria categoria){this.categoria=categoria;}

public double getPrecio(){
public void setPrecio(double precio){this.precio=precio;}

public int getStock(){return stock;}
public void setStock(int stock){this.stock=stock;}

public String getCaracteristicasEco(){return caracteristicasEco;}
public void setCaracteristicaseco(String caracteristicasEco){this.caracteristicasEco=caracteristicasEco;}
 }
}