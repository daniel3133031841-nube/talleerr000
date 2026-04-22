/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemplomvc.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danielhernandez
 */
public class ProfesorDAO {
    
    public static List<Profesor>listprofesores=new ArrayList();
    
    public boolean guardarprofesor(Profesor pro){
       

            
           return listprofesores.add(pro); 
    }
    
    public List<Profesor> consultarprofesores(){
        return listprofesores;
    }
    
    public boolean eliminarprofesor(int id){
     
        for (Profesor p : listprofesores) {
         
            
            if(p.getId()==id){
            
                listprofesores.remove(p);
                return true;
            
            }
            
        }
        return false;
    }
    
    public Profesor buscarpordoc(int id){
        for (Profesor p : listprofesores) {
           if( p.getId()==id){
               return p;
           }
            
        }
       return null;
        
    }
    
    public boolean actualizarpro(Profesor pactualizado){
       boolean actualizado=false;
       
       for (Profesor p : listprofesores) {
            if(p.getId()==pactualizado.getId()){
                listprofesores.remove(p);
                actualizado=listprofesores.add(pactualizado);
                
            }
            
        }
        
        return actualizado;
    }
    

    
}
