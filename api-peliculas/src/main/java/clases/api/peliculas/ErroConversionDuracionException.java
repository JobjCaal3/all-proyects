/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases.api.peliculas;

public class ErroConversionDuracionException extends RuntimeException {
    private String mensaje;
    public ErroConversionDuracionException(String mensaje) {
        this.mensaje = mensaje;
    }
    @Override
    public String getMessage(){
        return this.mensaje;
    }
}
