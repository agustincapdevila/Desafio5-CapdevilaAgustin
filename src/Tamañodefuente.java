/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author User
 */
public class Tamañodefuente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Tamañodefuente.class.getName());

    public Tamañodefuente() {
        initComponents();
        comboTamaño.addActionListener(e -> {
            String valor = (String) comboTamaño.getSelectedItem();
            int tamaño = Integer.parseInt(valor);
            lblTexto.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, tamaño));
        });
    
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTexto = new javax.swing.JLabel();
        comboTamaño = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTexto.setText("Texto de ejemplo");
        getContentPane().add(lblTexto, new org.netbeans.lib.awtextra.AbsoluteConstraints(214, 107, 170, 28));

        comboTamaño.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "12", "14", "16", "18", "20" }));
        getContentPane().add(comboTamaño, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 107, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new Tamañodefuente().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbTamaño;
    private javax.swing.JComboBox<String> cmbTamaño1;
    private javax.swing.JComboBox<String> comboTamaño;
    private javax.swing.JLabel lblTexto;
    // End of variables declaration//GEN-END:variables
}
