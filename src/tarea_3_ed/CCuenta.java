
package tarea_3_ed;

/**
 * Clase que representa una cuenta bancaria con operaciones básicas
 * @author Elena
 * @version 1.0
 */

public class CCuenta {


    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInterés;

    public CCuenta()
    {
    }

    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
    }
    
    /**
     * Devuelve el saldo actual de la cuenta
     * @return El saldo disponible en tipo double
     */

    public double estado()
    {
        return saldo;
    }
    
    /**
     * Permite ingresar dinero en la cuenta
     * @param cantidad La cantidad de dinero a ingresar
     * @throws Exception Si la cantidad es negativa
     */

    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }
    
    /**
     * Permite retirar dinero de la cuenta
     * @param cantidad La cantidad de dinero a retirar
     * @throws Exception Si la cantidad es negativa o no hay saldo suficiente
     */

    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
}

