
package logic;


public class Squirtle extends Pokemon implements IAgua{

    public Squirtle() {
    }
    

    @Override
    protected void atacarPlacaje() {
        System.out.println("Hola soy Squirtle y este es mi ataque PLACAJE");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy Squirtle y este es mi ataque ARAÑAZO");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola soy Squirtle y este es mi ataque MORDISCO");
    }

    @Override
    public void atacarIdrobomba() {
        System.out.println("Hola soy Squirtle y este es mi ataque HIDROBOMBA");
    }

    @Override
    public void atacarBurbuja() {
        System.out.println("Hola soy Squirtle y este es mi ataque BURBUJA");
    }

    @Override
    public void atacarPistolaagua() {
        System.out.println("Hola soy Squirtle y este es mi ataque PISTOLA AGUA");
    }
    
    
}
