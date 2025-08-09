
package logic;


public class Pikachu extends Pokemon implements IElectrico{

    public Pikachu() {
    }
    

    @Override
    protected void atacarPlacaje() {
        System.out.println("Hola soy Pikachu y este es mi ataque PLACAJE");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy Pikachu y este es mi ataque ARAÑAZO");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola soy Pikachu y este es mi ataque MORDISCO");
    }

    @Override
    public void atacarImpactrueno() {
        System.out.println("Hola soy Pikachu y este es mi ataque IMPACTRUENO");
    }

    @Override
    public void atacarPuniotrueno() {
        System.out.println("Hola soy Pikachu y este es mi ataque PUÑOTRUENO");
    }
    
}
