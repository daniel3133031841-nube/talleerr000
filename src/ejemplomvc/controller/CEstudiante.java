
package ejemplomvc.controller;

import ejemplomvc.model.Estudiante;
import ejemplomvc.model.EstudianteDAO;
import ejemplomvc.view.ScreenManager;
import ejemplomvc.view.VEstudiante;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class CEstudiante implements ActionListener{
    
    

    private VEstudiante vista;
    private EstudianteDAO dao;

  
    public CEstudiante(VEstudiante vista, EstudianteDAO dao) {
        this.vista = vista;
        this.dao = dao;

        this.vista.getBtnRegistrar().addActionListener(this);
        this.vista.getBtnBuscar().addActionListener(this);
        this.vista.getBtnModificar().addActionListener(this);
        this.vista.getBtnEliminar().addActionListener(this);
        
        
    this.vista.addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosing(java.awt.event.WindowEvent e) {

            ScreenManager.cerrarEstudiantes(CEstudiante.this);
        }
    });
        
        
        
        llenarTabla();
       
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
       //  Identificar qué botón disparó el evento
        if (e.getSource() == vista.getBtnRegistrar()) {
            registrar();
        } else if (e.getSource() == vista.getBtnBuscar()) {
            consultar();
        } else if (e.getSource() == vista.getBtnModificar()) {
            actualizar();
        } else if (e.getSource() == vista.getBtnEliminar()) {
            eliminar();
        }
    }

    
private void registrar() {
        try {
            Estudiante est = capturarDatos();
            if (dao.guardar(est)) {
                JOptionPane.showMessageDialog(vista, "Estudiante guardado.");
               llenarTabla();
                limpiarCampos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error en datos: " + ex.getMessage());
        }
    }

    private void consultar() {
        String doc = vista.getTxtId().getText();
        Estudiante est = dao.buscarPorDocumento(doc);
        
        if (est != null) {
            // Llenamos los campos de la vista con lo que encontró el DAO
            vista.getTxtNombre().setText(est.getNombre());
            vista.getTxtApellido().setText(est.getApellido());
            vista.getTxtPromedio().setText(String.valueOf(est.getPromedio()));
        } else {
            JOptionPane.showMessageDialog(vista, "Estudiante no encontrado.");
        }
    }

    private void actualizar() {
        String doc = vista.getTxtId().getText();
        try {
            // Creamos un objeto con los nuevos datos de los campos
            Estudiante actualizado = capturarDatos();
           
            // El DAO busca el existente y reemplaza sus datos
            if (dao.actualizarDatos(actualizado)) {
                JOptionPane.showMessageDialog(vista, "actualizado con éxito.");
                 llenarTabla();
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo actualizar.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar.");
        }
    }

    private void eliminar() {
        String doc = vista.getTxtId().getText();
        if (dao.eliminar(doc)) {
            JOptionPane.showMessageDialog(vista, "Estudiante eliminado.");
            limpiarCampos();
            llenarTabla();
        } else {
            JOptionPane.showMessageDialog(vista, "No se encontró el registro.");
        }
    }
    
    
    public void llenarTabla() {
       
        DefaultTableModel modeloTabla = (DefaultTableModel) vista.getTblEstudiantes().getModel();
        
        
        
        
        modeloTabla.setRowCount(0);

       
        List<Estudiante> lista = dao.consultarTodos();

        
        Object[] fila = new Object[4]; 
        for (Estudiante est : lista) {
            fila[0] = est.getId();
            fila[1] = est.getNombre();
            fila[2] = est.getApellido();
            fila[3] = est.getPromedio();
            modeloTabla.addRow(fila);
        }
    }
    
    
    

    private Estudiante capturarDatos() {
        
        return new Estudiante(
            vista.getTxtId().getText(),
            vista.getTxtNombre().getText(),
            vista.getTxtApellido().getText(),
            Double.parseDouble(vista.getTxtPromedio().getText())
        );
    }

    private void limpiarCampos() {
        vista.getTxtId().setText("");
        vista.getTxtNombre().setText("");
        vista.getTxtApellido().setText("");
        vista.getTxtPromedio().setText("");
        vista.getTxtId().requestFocus();
    }
    
    
    
    public void finalizar() {
    
    this.vista.dispose();
    
   
    this.vista = null;
    this.dao = null; 
    
    System.out.println("Controlador y referencias liberadas.");
}
    
}
