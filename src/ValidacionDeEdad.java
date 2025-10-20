/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author User
 */
public class ValidacionDeEdad extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ValidacionDeEdad.class.getName());

 
    public ValidacionDeEdad() {
        initComponents();
        btnValidar.addActionListener(e -> validarEdad());
    }
    private void validarEdad() {
        try {
            int edad = Integer.parseInt(txtEdad.getText().trim());

            if (edad < 18) {
                javax.swing.JOptionPane.showMessageDialog(this, "Sos menor de edad", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Bienvenido!", "Acceso permitido", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor ingresá un número válido", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblEdad = new javax.swing.JLabel();
        txtEdad = new javax.swing.JTextField();
        btnValidar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblEdad.setText("Edad");
        getContentPane().add(lblEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 37, -1));
        getContentPane().add(txtEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 70, 71, -1));

        btnValidar.setText("Validar");
        getContentPane().add(btnValidar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 110, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

   
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new ValidacionDeEdad().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnValidar;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JTextField txtEdad;
    // End of variables declaration//GEN-END:variables
}
