package App;

import modelo.*;

public class Main {
    public static void main (String[] args){
        //personaje principal Arturo
        Arturo arturo = new Arturo("Arturo",100,5);
        arturo.caminar();
        arturo.cocinar();
        arturo.servir();

        //Ingredientes de la receta inicial
        Ingrediente tomate = new Ingrediente("tomate");
        Ingrediente Lechuga = new Ingrediente ("lechuga");
        Ingrediente cebolla = new Ingrediente("cebolla");

        IngredienteNolavable pan = new IngredienteNolavable("pan");
        IngredienteNolavable carne = new IngredienteNolavable("carne");
        IngredienteNolavable salsa = new IngredienteNolavable("salsa");

        //Receta 1 hamburguesa
        Receta hamburguesa = new Receta ("hamburguesa");
        hamburguesa.agregarIngrediente(pan);
        hamburguesa.agregarIngrediente(Lechuga);
        hamburguesa.agregarIngrediente(tomate);
        hamburguesa.agregarIngrediente(carne);
        hamburguesa.agregarIngrediente(cebolla);
        hamburguesa.agregarIngrediente(salsa);

        Lechuga.lavar();
        tomate.lavar();
        cebolla.lavar();
        carne.cocinar();
        hamburguesa.mostrarReceta();

        //verifica si esta correcta la receta
        boolean ok = hamburguesa.validarPreparacion();

        //resultado para el cliente
        if(ok) {
            System.out.println("Cliente satisfecho");
        }else{
            System.out.println("Cliente molesto");
        }

        //prueba del sistema cliente
        Cliente c1= new Cliente("Leler",10,hamburguesa);
        c1.empezarAEsperar();
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        c1.recibirPedido();






    }
}
