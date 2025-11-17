package Ejercicio1.controlador;

import Ejercicio1.modelo.Conversor;
import Ejercicio1.vista.Vista2;

import javax.swing.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Controlador {
    private final Conversor conversor;
    private final Vista2 ventana;
    private final DecimalFormat df;

    public Controlador(Conversor conversor, Vista2 ventana) {
        this.conversor = conversor;
        this.ventana = ventana;

        // Formato con coma como separador decimal (es-AR)
        DecimalFormatSymbols sym = new DecimalFormatSymbols(new Locale("es", "AR"));
        sym.setDecimalSeparator(',');
        sym.setGroupingSeparator('.');
        df = new DecimalFormat("#,##0.##", sym);

        initListeners();
    }

    private void initListeners() {
        ventana.btnConvertir.addActionListener(e -> convertir());
        ventana.txtEntrada.addActionListener(e -> convertir()); // Enter también convierte
    }

    private void convertir() {
        try {
            double valor = parseNumero(ventana.txtEntrada.getText());
            int idx = ventana.cboSeleccion.getSelectedIndex(); // 0: C→F, 1: F→C

            double res = (idx == 0)
                    ? conversor.celsiusAFahrenheit(valor)
                    : conversor.fahrenheitACelsius(valor);

            ventana.txtSalida.setText(df.format(res));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(ventana,
                    "Ingresá un valor numérico válido (ej: 36.6 o 36,6).",
                    "Dato incorrecto",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    // Acepta "36,6" o "36.6"
    private double parseNumero(String texto) {
        if (texto == null) throw new NumberFormatException();
        String t = texto.trim();
        if (t.isEmpty()) throw new NumberFormatException();
        // Normalizamos coma → punto para parsear
        t = t.replace(',', '.');
        return Double.parseDouble(t);
    }
    public class Main {
    public static void main(String[] args) {

        // Crear modelo
        Conversor conversor = new Conversor();

        // Crear vista
        Vista2 ventana = new Vista2();

        // Crear controlador
        Controlador controlador = new Controlador(conversor, ventana);

        // Mostrar ventana
        controlador.mostrar();
    }
}

    public void mostrar() { ventana.setVisible(true); }
}
