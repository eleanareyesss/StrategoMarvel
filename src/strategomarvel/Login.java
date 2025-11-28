
package strategomarvel;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Login extends javax.swing.JFrame {
ArrayList<Logs> Todoslos_Logs;
ArrayList<Usuario> Usuarios;
boolean CT_Nombre_Clickeado= false;
boolean CT_Pass_Clickeado= false;
    /**
     * Creates new form Login
     */
    public Login(ArrayList UsuariosObtenidos, ArrayList<Logs> Todoslos_Logs_A) {
        Usuarios = new ArrayList<Usuario>();
        if (UsuariosObtenidos != null) {
            Usuarios = UsuariosObtenidos;
        }
        
         Todoslos_Logs = new ArrayList<Logs>();
        if(Todoslos_Logs_A != null){
            Todoslos_Logs= Todoslos_Logs_A;
        }

        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        RegresarBoton = new javax.swing.JButton();
        IniciarSesion = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jPasswordField1 = new javax.swing.JPasswordField();
        UsuarioTitle = new javax.swing.JLabel();
        ContraseñaTitle = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(700, 495));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        RegresarBoton.setBackground(new java.awt.Color(0, 51, 0));
        RegresarBoton.setFont(new java.awt.Font("Kristen ITC", 1, 15)); // NOI18N
        RegresarBoton.setForeground(new java.awt.Color(255, 255, 255));
        RegresarBoton.setText("Regresar");
        RegresarBoton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RegresarBotonMouseClicked(evt);
            }
        });
        RegresarBoton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegresarBotonActionPerformed(evt);
            }
        });
        jPanel1.add(RegresarBoton, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 400, 150, 40));

        IniciarSesion.setBackground(new java.awt.Color(0, 51, 0));
        IniciarSesion.setFont(new java.awt.Font("Kristen ITC", 1, 15)); // NOI18N
        IniciarSesion.setForeground(new java.awt.Color(255, 255, 255));
        IniciarSesion.setText("Iniciar Sesión");
        IniciarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                IniciarSesionMouseClicked(evt);
            }
        });
        jPanel1.add(IniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 350, 150, 40));

        jTextField1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextField1MouseClicked(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 152, 140, 40));

        jPasswordField1.setText("dFiel");
        jPasswordField1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPasswordField1MouseClicked(evt);
            }
        });
        jPanel1.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 222, 140, 40));

        UsuarioTitle.setFont(new java.awt.Font("Kristen ITC", 1, 12)); // NOI18N
        UsuarioTitle.setText("Usuario");
        jPanel1.add(UsuarioTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 90, -1));

        ContraseñaTitle.setFont(new java.awt.Font("Kristen ITC", 1, 12)); // NOI18N
        ContraseñaTitle.setText("Contraseña");
        jPanel1.add(ContraseñaTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 200, 90, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/plantillas/Iniciar Sesión.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 490));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void RegresarBotonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegresarBotonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RegresarBotonActionPerformed

    private void RegresarBotonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RegresarBotonMouseClicked
        MenuDeInicio ObjetoMenuInicial = new MenuDeInicio(Usuarios, this.Todoslos_Logs);
        ObjetoMenuInicial.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_RegresarBotonMouseClicked

    private void jPasswordField1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPasswordField1MouseClicked
     if(!CT_Pass_Clickeado){
    jPasswordField1.setText("");
    CT_Pass_Clickeado= true;
}
    }//GEN-LAST:event_jPasswordField1MouseClicked

    private void jTextField1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField1MouseClicked
   if(!CT_Nombre_Clickeado){
    jTextField1.setText("");
    CT_Nombre_Clickeado= true;
}
    }//GEN-LAST:event_jTextField1MouseClicked

    private void IniciarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_IniciarSesionMouseClicked

        String Nombre = jTextField1.getText();
        String Pass = jPasswordField1.getText();

        for (int i = 0; i < Usuarios.size(); i++) {
            if (Usuarios.get(i).getUser().equals(Nombre) && Usuarios.get(i).isActivo()) {
                if (Usuarios.get(i).getContra().equals(Pass)) {

                    JOptionPane.showMessageDialog(null, "Inicio de Sesion Correcto");

                    MenuPrincipal ObjetoMenuPrincipal = new MenuPrincipal(i, Usuarios,true, this.Todoslos_Logs );
                    ObjetoMenuPrincipal.setVisible(true);

                    this.dispose();

                        return;

                } else {
            
                    JOptionPane.showMessageDialog(null, "Contraseña Incorrecta");
                    return;
                }
            } 
        }
        
          JOptionPane.showMessageDialog(null, "El Usuario no Existe");
    }//GEN-LAST:event_IniciarSesionMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login(null, null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ContraseñaTitle;
    private javax.swing.JButton IniciarSesion;
    private javax.swing.JButton RegresarBoton;
    private javax.swing.JLabel UsuarioTitle;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
