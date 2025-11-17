/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2.Controlador;
import Ejercicio2.modelo.Tarea;
import Ejercicio2.vista.frmGestorTareas;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class ControladorTareas {

    private final frmGestorTareas ventana;
    private final DefaultListModel<Tarea> listaTareas;

    public ControladorTareas(frmGestorTareas ventana) {
        this.ventana = ventana;

        // Modelo de la lista
        this.listaTareas = new DefaultListModel<>();
        this.ventana.lstTareas.setModel(listaTareas);

        // Listeners
        this.ventana.btnAgregar.addActionListener(e -> agregarTarea());
        this.ventana.btnCompletar.addActionListener(e -> marcarCompletada());
        this.ventana.txtTarea.addActionListener(e -> agregarTarea()); // Enter
    }

    private void agregarTarea() {
        String descripcion = ventana.txtTarea.getText().trim();

        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(ventana,
                    "Escribí el nombre de la tarea.",
                    "Falta información",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Tarea nuevaTarea = new Tarea(descripcion);
        listaTareas.addElement(nuevaTarea);
        ventana.txtTarea.setText("");
        ventana.txtTarea.requestFocus();
    }

    private void marcarCompletada() {
        int indice = ventana.lstTareas.getSelectedIndex();

        if (indice == -1) {
            JOptionPane.showMessageDialog(ventana,
                    "Seleccioná alguna tarea primero.",
                    "Sin selección",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Tarea tareaActual = listaTareas.getElementAt(indice);
        tareaActual.setCompletada(true);
        listaTareas.setElementAt(tareaActual, indice); // refresca el texto (toString)
    }

    public void mostrar() {
        ventana.setVisible(true);
    }
}
