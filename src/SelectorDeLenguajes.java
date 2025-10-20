/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author User
 */
public class SelectorDeLenguajes extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SelectorDeLenguajes.class.getName());

    public SelectorDeLenguajes() {
        initComponents();
        String[] lenguajes = {"Java", "Python", "C++", "JavaScript", "C#", "PHP"};
        lstLenguajes.setListData(lenguajes);

        // --- Doble clic ---
        lstLenguajes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) { // doble clic
                    String seleccionado = lstLenguajes.getSelectedValue();
                    mostrarInfo(seleccionado);
                }
            }
        });
    
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        lstLenguajes = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lstLenguajes.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Java", "Python", "C++", "JavaScript", "C#" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(lstLenguajes);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, 280, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mostrarInfo(String lenguaje) {
         String mensaje;
    switch (lenguaje) {
        case "Java":
            mensaje = "Java: Lenguaje orientado a objetos, muy usado en backend y Android.";
            break;
        case "Python":
            mensaje = "Python: Lenguaje multipropósito, ideal para IA, web y ciencia de datos.";
            break;
        case "C++":
            mensaje = "C++: Lenguaje de alto rendimiento, usado en videojuegos y sistemas.";
            break;
        case "JavaScript":
            mensaje = "JavaScript: Lenguaje principal del desarrollo web front-end.";
            break;
        case "C#":
            mensaje = "C#: Lenguaje de Microsoft, usado con .NET para aplicaciones de escritorio y web.";
            break;
        default:
            mensaje = "Lenguaje no reconocido.";
    }

    javax.swing.JOptionPane.showMessageDialog(
        this,
        mensaje,
        "Información",
        javax.swing.JOptionPane.INFORMATION_MESSAGE
    );
    
        
    }
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new SelectorDeLenguajes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<String> lstLenguajes;
    // End of variables declaration//GEN-END:variables
}
