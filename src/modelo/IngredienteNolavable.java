package modelo;

public class IngredienteNolavable extends Ingrediente {

    public IngredienteNolavable (String nombre){
        super (nombre);
    }
    @Override
    public void cocinar(){
        cocinado = true;
        System.out.println(nombre+" fue cocinado");
    }
}
