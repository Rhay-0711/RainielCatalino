/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datosParticipante;

import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class procesarDatos {

    private datosParticipanteGUI datosParticipante;
    private String nombre;
    private String apellido;
    private String matricula;
    private String cuatrimestre;

    public procesarDatos(datosParticipanteGUI datosParticipante) {
        this.datosParticipante = datosParticipante;
    }

    public void capturarDatos() {
        nombre = datosParticipante.getnombre().getText();
        apellido = datosParticipante.getapellidos().getText();
        matricula = datosParticipante.getmatricula().getText();
        cuatrimestre = datosParticipante.getcuatrimestre().getText();
    }

    public void presentarDatos() {

        JOptionPane.showMessageDialog(null, "Nombre: " + nombre + "\nApellidos: " + apellido
                + "\nMatricula: " + matricula + "\nCuatrimestre: " + cuatrimestre);

    }

}
