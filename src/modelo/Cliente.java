package modelo;

public class Cliente {

    String nombre;
    int paciencia;
    boolean pedidoRecibido;
    int puntosSatisfaccion;
    boolean activo;

    Receta recetaSolicitada;

    //conductor
    public Cliente (String nombre, int pacienciaInicial, Receta receta){
        this.nombre = nombre;
        this.paciencia = pacienciaInicial;
        this.pedidoRecibido = false;
        this.puntosSatisfaccion = 0;
        this.activo = true;
        this.recetaSolicitada = receta;
    }

    // llega cliente
    public void llegar(){
        System.out.println(nombre + "llego");
        System.out.println("Quiere: " + recetaSolicitada.getNombre());
        empezarAEsperar();
    }
    // El cliente comienza a esperar
    public void empezarAEsperar(){
        new Thread (() -> {
            while (activo && !pedidoRecibido) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                paciencia--;
                System.out.println("paciencia de " + nombre + ": " + paciencia);
                if (paciencia <= 0) {
                    System.out.println(nombre + "Se fue");
                    activo = false;
                }
            }
        }).start();

        }

        // El cliente recibe el pedido
        public void recibirPedido(){
        if (!activo) {
            System.out.println(nombre + "Se fue");
            return;
        }
            pedidoRecibido = true;

            if(paciencia > 70){
                puntosSatisfaccion=100;
            }
            else if (paciencia > 40){
                puntosSatisfaccion= 70;
            } else if (paciencia >10) {
                puntosSatisfaccion= 40;
            }
            else{
                puntosSatisfaccion= 10;
            }
            System.out.println(nombre+" recibio el pedido");
            System.out.println("Satisfaccion: "+puntosSatisfaccion);
        }

        //getters metodo que sirvepara obtener(leer)
        public Receta getRecetaSolicitada(){
        return recetaSolicitada;
        }

        public boolean estaActivo(){
        return activo;
        }
    }

