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

}
