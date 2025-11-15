/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenfinal;


public class Comida {

   
    public Integer getCodigo() {
        return codigo;
    }

  
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

   
    public String getComida() {
        return comida;
    }

    public void setComida(String comida) {
        this.comida = comida;
    }

   
    public Integer getCantidad() {
        return cantidad;
    }

    
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    
    public Integer getPrecio() {
        return precio;
    }

    
    public void setPrecio(Integer precio) {
        this.precio = precio;
    }

    private Integer codigo;
    private String comida;
    private Integer cantidad;
    private Integer precio;
    public Comida (Integer codigo, String comida, Integer cantidad, Integer precio){
        this.codigo=codigo;
        this.comida=comida;
        this.cantidad=cantidad;
        this.precio=precio;
    }
    
}