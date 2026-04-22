/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemplomvc.controller;
import ejemplomvc.model.Profesor;
import ejemplomvc.model.ProfesorDAO;
import ejemplomvc.view.VProfesor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author danielhernandez
 */
public class CProfesor implements ActionListener {
    
    private VProfesor vista;
    private ProfesorDAO dao;

    public CProfesor(VProfesor vista, ProfesorDAO dao) {
        this.vista = vista;
        this.dao = dao;
        
        this.vista.getBtnRegistrar().addActionListener(this);
        this.vista.getBtnBuscar().addActionListener(this);
        this.vista.getBtnActualizar().addActionListener(this);
        this.vista.getBtnEliminar().addActionListener(this);

         
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnRegistrar()) {
           registrar();
        } else if (e.getSource() == vista.getBtnBuscar()) {
           
        } else if (e.getSource() == vista.getBtnActualizar()) {
          
        } else if (e.getSource() == vista.getBtnEliminar()) {
           
        }
    }
    
    private void registrar() {
        try {
            Profesor p = capturarDatos();
            if (dao.guardarprofesor(p)){
                JOptionPane.showMessageDialog(vista, "profesor guardado.");
             llenarTabla();
                limpiarCampos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error en datos: " + ex.getMessage());
        }
    }
    
  
   
    
     public void llenarTabla() {
        //  Obtener el modelo de la tabla de la vista
        DefaultTableModel modeloTabla = (DefaultTableModel) vista.getTblProfesores().getModel();
        
        
        //  Limpiar la tabla para evitar datos duplicados
        modeloTabla.setRowCount(0);

        //  Pedir la lista de estudiantes al DAO
        List<Profesor> lista = dao.consultarprofesores();

        //  Recorrer la lista y agregar cada estudiante como una fila
        Object[] fila = new Object[4]; // 4 columnas: Doc, Nombre, Apellido, Nota
        for (Profesor p : lista) {
            fila[0] = p.getId();
            fila[1] = p.getNombre();
            fila[2] = p.getApellido();
            
            modeloTabla.addRow(fila);
        }
    }
    
    
    
    
     private Profesor capturarDatos() {
        // Extrae los datos de la vista y crea el objeto
        Profesor p = new Profesor(Integer.parseInt(vista.getTxtId().getText()), vista.getTxtNombre().getText(),vista.getTxtApellido().getText());
    
     return p;
     }

    
     
     private void limpiarCampos() {
        vista.getTxtId().setText("");
        vista.getTxtNombre().setText("");
        vista.getTxtApellido().setText("");
    
        vista.getTxtId().requestFocus();
    }
    
     
       public void finalizar() {
    // Romper el vínculo con la vista
    this.vista.dispose();
    
    // Limpiar las variables internas
    this.vista = null;
    this.dao = null; 
    
    System.out.println("Controlador y referencias liberadas.");
}
    
}
