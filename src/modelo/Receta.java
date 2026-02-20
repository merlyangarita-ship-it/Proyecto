package modelo;

import java.util.ArrayList;

public class Receta {
    String nombre;
    ArrayList<Ingrediente> ingredientes;

    public Receta (String nombre){
        this.nombre = nombre;
        this.ingredientes = new ArrayList<>();
    }
    public void agregarIngrediente (Ingrediente ingrediente){
        ingredientes.add(ingrediente);
        System.out.println(ingrediente.nombre +" agregado a la receta");
    }
    public void mostrarReceta(){
        System.out.println("Receta:"+ nombre);
        for (Ingrediente i: ingredientes){
            i.estado();
        }
    }
    public boolean validarPreparacion(){
        for (Ingrediente i : ingredientes){
            if (!(i instanceof IngredienteNolavable)){
                if (! i.lavado){
                    System.out.println("Error: "+i.nombre +"no lavado");
                    return false;
                }
            }
            if (i.nombre.equalsIgnoreCase("carne")){
                if(! i.cocinado){
                    System.out.println("Error: carne cruda!");
                    return false;
                }
            }
        }
        return true;
    }
    public String getNombre(){
        return nombre;
    }

}
