
package ejemplomvc.controller;

import ejemplomvc.model.Estudiante;
import ejemplomvc.model.Materia;
import ejemplomvc.model.MateriaDAO;
import ejemplomvc.model.Profesor;
import ejemplomvc.view.VMateria;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;



public class CMateria  implements ActionListener{
    
    VMateria vista;
    MateriaDAO dao;

    public CMateria(VMateria vista, MateriaDAO dao) {
        this.vista = vista;
        this.dao = dao;
        
         this.vista.getBtnRegistrar().addActionListener(this);
        this.vista.getBtnBuscar().addActionListener(this);
        this.vista.getBtnActualizar().addActionListener(this);
        this.vista.getBtnEliminar().addActionListener(this);
    }
    
    
    private Materia capturardatos(){
        
    
    
        return new Materia(Integer.parseInt(vista.getTxtId().getText()),vista.getTxtNombre().getText(),Integer.parseInt(vista.getTxtCreditos().getText()));
        
        
  
        }
    

    private void registrarmateria(){
        try {
            Materia m=capturardatos();
            if(dao.registrarmateria(m));
            JOptionPane.showMessageDialog(vista, "Materia guardada.");
            llenarTabla();
            limpiarCampos();
        }
        catch(Exception e){
            System.out.println("error al ingresar datos");
            
        }
    }
    
    public void llenarTabla() {
        
        DefaultTableModel modeloTabla = (DefaultTableModel) vista.getTbMaterias().getModel();
        
        
      
        modeloTabla.setRowCount(0);

      
        List<Materia> lista = dao.consultarmaterias();

        
        Object[] fila = new Object[4]; 
        for (Materia p : lista) {
            fila[0] = p.getId();
            fila[1] = p.getNombre();
            fila[2] = p.getCreditos();
            
            modeloTabla.addRow(fila);
        }
    }
    private void limpiarCampos() {
        vista.getTxtId().setText("");
        vista.getTxtNombre().setText("");
        vista.getTxtCreditos().setText("");
    
        vista.getTxtId().requestFocus();
    }
    public void finalizar() {
    
    this.vista.dispose();
    
    
    this.vista = null;
    this.dao = null; 
    
    System.out.println("Controlador y referencias liberadas.");
    
}

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnRegistrar()) {
           registrarmateria();
        } else if (e.getSource() == vista.getBtnBuscar()) {
            
        } else if (e.getSource() == vista.getBtnActualizar()) {
          
        } else if (e.getSource() == vista.getBtnEliminar()) {
           
        }
    }
    
   
    }
    
    


      
         
    
    
    

   
         



 

    
