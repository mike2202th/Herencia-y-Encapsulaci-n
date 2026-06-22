
package pruebaautomovil;

public class PruebaAutoMovil {
    public static void main(String[] args) {
        
        AutoMovil auto = new AutoMovil();
        auto.setMarca("Toyota");
        auto.setModelo("Corolla");
        auto.setAño(2023);
        auto.setColor("Blanco");

        System.out.println("Marca: " + auto.getMarca());
        System.out.println("Modelo: " + auto.getColor());
        System.out.println("Anio: " + auto.getAño());
        System.out.println("Color: " + auto.getColor());
        auto.encender();
        auto.acelerar();

        System.out.println("\n--- Honda Civic ---");
        HondaCivic honda = new HondaCivic();
        honda.setMarca("Honda");
        honda.setModelo("Civic");
        honda.setAño(2024);
        honda.setColor("Rojo");

        System.out.println("Marca: " + honda.getMarca());
        System.out.println("Modelo: " + honda.getColor());
        System.out.println("Año: " + honda.getAño());
        System.out.println("Color: " + honda.getColor());
        honda.encender(); 
        honda.acelerar(); 
        honda.frenar();
        honda.apagar();
    }   
}
