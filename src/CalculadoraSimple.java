/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author User
 */
public class CalculadoraSimple extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CalculadoraSimple.class.getName());
    
        double num1 = 0, num2 = 0;
        String operador = "";
        boolean nuevoNumero = true;
        boolean esperandoResultado = false;

    
    public CalculadoraSimple() {
        initComponents();
      
btnUno.addActionListener(e -> agregarNumero("1"));
btnDos.addActionListener(e -> agregarNumero("2"));
btnTres.addActionListener(e -> agregarNumero("3"));
btnCuatro.addActionListener(e -> agregarNumero("4"));
btnCinco.addActionListener(e -> agregarNumero("5"));
btnSeis.addActionListener(e -> agregarNumero("6"));
btnSiete.addActionListener(e -> agregarNumero("7"));
btnOcho.addActionListener(e -> agregarNumero("8"));
btnNueve.addActionListener(e -> agregarNumero("9"));
btnCero.addActionListener(e -> agregarNumero("0"));

btnSuma.addActionListener(e -> prepararOperacion("+"));
btnResta.addActionListener(e -> prepararOperacion("-"));
btnMultiplicacion.addActionListener(e -> prepararOperacion("*"));
btnDivision.addActionListener(e -> prepararOperacion("/"));


btnIgual.addActionListener(e -> calcularResultado());
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        btnUno = new javax.swing.JButton();
        btnDos = new javax.swing.JButton();
        btnTres = new javax.swing.JButton();
        btnCuatro = new javax.swing.JButton();
        btnCinco = new javax.swing.JButton();
        btnSeis = new javax.swing.JButton();
        btnSiete = new javax.swing.JButton();
        btnOcho = new javax.swing.JButton();
        btnNueve = new javax.swing.JButton();
        btnCero = new javax.swing.JButton();
        btnIgual = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        btnSuma = new javax.swing.JButton();
        btnResta = new javax.swing.JButton();
        btnMultiplicacion = new javax.swing.JButton();
        btnDivision = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTextField1.setName("txtResultado"); // NOI18N
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(84, 32, 211, -1));

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnUno.setText("1");
        btnUno.setName(""); // NOI18N
        btnUno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUnoActionPerformed(evt);
            }
        });
        jPanel2.add(btnUno, new org.netbeans.lib.awtextra.AbsoluteConstraints(58, 14, -1, -1));

        btnDos.setText("2");
        btnDos.setToolTipText("");
        btnDos.setName(""); // NOI18N
        jPanel2.add(btnDos, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 11, -1, -1));

        btnTres.setText("3");
        btnTres.setName(""); // NOI18N
        jPanel2.add(btnTres, new org.netbeans.lib.awtextra.AbsoluteConstraints(323, 14, -1, -1));

        btnCuatro.setText("4");
        btnCuatro.setName(""); // NOI18N
        jPanel2.add(btnCuatro, new org.netbeans.lib.awtextra.AbsoluteConstraints(58, 46, -1, -1));

        btnCinco.setText("5");
        btnCinco.setName(""); // NOI18N
        jPanel2.add(btnCinco, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 46, -1, -1));

        btnSeis.setText("6");
        btnSeis.setName(""); // NOI18N
        jPanel2.add(btnSeis, new org.netbeans.lib.awtextra.AbsoluteConstraints(323, 43, -1, -1));

        btnSiete.setText("7");
        btnSiete.setName(""); // NOI18N
        jPanel2.add(btnSiete, new org.netbeans.lib.awtextra.AbsoluteConstraints(58, 78, -1, -1));

        btnOcho.setText("8");
        btnOcho.setName(""); // NOI18N
        jPanel2.add(btnOcho, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 78, -1, -1));

        btnNueve.setText("9");
        btnNueve.setName(""); // NOI18N
        jPanel2.add(btnNueve, new org.netbeans.lib.awtextra.AbsoluteConstraints(323, 78, -1, -1));

        btnCero.setText("0");
        btnCero.setName(""); // NOI18N
        jPanel2.add(btnCero, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 119, -1, -1));

        btnIgual.setText("=");
        btnIgual.setName(""); // NOI18N
        jPanel2.add(btnIgual, new org.netbeans.lib.awtextra.AbsoluteConstraints(323, 119, -1, -1));

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnSuma.setText("Suma");
        btnSuma.setName(""); // NOI18N
        jPanel3.add(btnSuma, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 26, -1, -1));

        btnResta.setText("Resta");
        btnResta.setName(""); // NOI18N
        jPanel3.add(btnResta, new org.netbeans.lib.awtextra.AbsoluteConstraints(109, 26, -1, -1));

        btnMultiplicacion.setText("Multiplicacion");
        btnMultiplicacion.setName(""); // NOI18N
        jPanel3.add(btnMultiplicacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(199, 26, -1, -1));

        btnDivision.setText("Division");
        btnDivision.setName(""); // NOI18N
        jPanel3.add(btnDivision, new org.netbeans.lib.awtextra.AbsoluteConstraints(316, 26, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(90, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUnoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUnoActionPerformed

    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new CalculadoraSimple().setVisible(true));
    }
 

private void agregarNumero(String num) {
    if (nuevoNumero || esperandoResultado) {
        jTextField1.setText(num);
        nuevoNumero = false;
        esperandoResultado = false;
    } else {
        jTextField1.setText(jTextField1.getText() + num);
    }
}

private void prepararOperacion(String op) {
    num1 = Double.parseDouble(jTextField1.getText());
    operador = op;
    nuevoNumero = true;
}

private void calcularResultado() {
    num2 = Double.parseDouble(jTextField1.getText());
    double resultado = 0;

    switch (operador) {
        case "+": resultado = num1 + num2; break;
        case "-": resultado = num1 - num2; break;
        case "*": resultado = num1 * num2; break;
        case "/": resultado = (num2 != 0) ? num1 / num2 : 0; break;
    }

  
    if (resultado == (int) resultado) {
        jTextField1.setText(String.valueOf((int) resultado));
    } else {
        jTextField1.setText(String.valueOf(resultado));
    }

    nuevoNumero = true;
    esperandoResultado = true;

}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCero;
    private javax.swing.JButton btnCinco;
    private javax.swing.JButton btnCuatro;
    private javax.swing.JButton btnDivision;
    private javax.swing.JButton btnDos;
    private javax.swing.JButton btnIgual;
    private javax.swing.JButton btnMultiplicacion;
    private javax.swing.JButton btnNueve;
    private javax.swing.JButton btnOcho;
    private javax.swing.JButton btnResta;
    private javax.swing.JButton btnSeis;
    private javax.swing.JButton btnSiete;
    private javax.swing.JButton btnSuma;
    private javax.swing.JButton btnTres;
    private javax.swing.JButton btnUno;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables

    
}
