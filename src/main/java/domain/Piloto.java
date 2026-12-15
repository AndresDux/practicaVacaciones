package domain;

public class Piloto extends Persona {
    private int aniosExperiencia;

    public Piloto (int id, String nombre, int edad, int aniosExperiencia) {
        super(id, nombre, edad);
        this.aniosExperiencia = aniosExperiencia;
    }

    //GETTERS:
    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    //SETTERS:
    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }
}
