
package ejemplomvc.model;

import java.util.ArrayList;
import java.util.List;


public class MateriaDAO {
    
    public List<Materia>listmaterias=new ArrayList();
    
    public boolean registrarmateria(Materia m){
        return listmaterias.add(m);
    }
    
    public List<Materia> consultarmaterias(){
        return listmaterias;
    }
    
    public boolean eliminarmateria(int id){
        for(Materia m:listmaterias){
         
            if (m.getId()==id){
                listmaterias.remove(m);
                return true;
            }
        }
        return false;
        
    }
    public Materia buscarporid(int id){
        for (Materia m : listmaterias) {
            if(m.getId()==id){
                return m;
            }
            
        }
        return null;
        
    }
     public boolean actualizarmateria(Materia m){
          boolean p=false;
        for (Materia ma : listmaterias) {
            if(ma.getId()==m.getId()){
                listmaterias.remove(ma);
                listmaterias.add(m);
                p=listmaterias.add(m);
            }
        }
           return p;
    }
     
         public void matricularest(Estudiante est,String id){
        
        
        
        
    }
         
}
    
    
    

