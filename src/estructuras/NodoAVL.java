package estructuras;

public class NodoAVL {
    public Producto producto;
    public int altura;
    public NodoAVL izq;
    public NodoAVL der;

    public NodoAVL(Producto producto){
        this.producto=producto;
        this.altura=1;
        this.izq=null;
        this.der=null;
}
}
