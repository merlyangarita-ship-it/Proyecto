package modelo;

public class Arturo {
    String nombre;
    int energia;
    int velocidad;

    public Arturo(String nombre,int energia,int velocidad){
        this.nombre = nombre;
        this.energia = energia;
        this.velocidad = velocidad;
    }
    public void caminar(){
        System.out.println (nombre+ " está caminando por la cocina");
    }
    public void cocinar(){
        System.out.println (nombre+ " está cocinando");
    }
    public void servir(){
        System.out.println (nombre+ " está sirviendo el plato");
        }

    }

