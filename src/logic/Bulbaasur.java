
package logic;


public class Bulbaasur extends Pokemon  implements IPlanta{

    public Bulbaasur() {
    }
    

    @Override
    protected void atacarPlacaje() {
        System.out.println("Hola soy Bulbaasur y este es mi ataque PLACAJE");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola soy Bulbaasur y este es mi ataque Arañazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola soy Bulbaasur y este es mi ataque MORDISCO");
    }

    @Override
    public void atacarDrenaje() {
        System.out.println("Hola soy Bulbaasur y este es mi ataque DRENAJE");
    }

    @Override
    public void atacarParalizar() {
        System.out.println("Hola soy Bulbaasur y este es mi ataque PARALIZADAR");
    }
    
}
