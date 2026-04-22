
package ejemplomvc.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danielhernandez
 */
public class Materia {
    
    private int id;
    private String nombre;
    private int creditos;
    private Profesor profesora;
    private List<Estudiante>estudiantesma=new ArrayList();

        public Materia(int id, String nombre, int creditos, Profesor profesora) {
            this.id = id;
            this.nombre = nombre;
            this.creditos = creditos;
            this.profesora = profesora;
        }

    public Materia(int id, String nombre, int creditos) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    @Override
    public String toString() {
        return "Materia{" + "id=" + id + ", nombre=" + nombre + ", creditos=" + creditos + '}';
    }

   
    
    
    

    
        
    



 
    

  

    
    
    
    
}
