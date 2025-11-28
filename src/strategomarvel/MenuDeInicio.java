package strategomarvel;
import java.util.ArrayList;

public class MenuDeInicio extends javax.swing.JFrame {
    ArrayList<Usuario> Usuarios;
    ArrayList<Logs> Todoslos_Logs;

    public MenuDeInicio(ArrayList UsuariosObtenidos, ArrayList<Logs> Todoslos_Logs_A) {
        
           Usuarios = new ArrayList<Usuario>();
        if(UsuariosObtenidos != null){
            Usuarios= UsuariosObtenidos;
        }
        
           Todoslos_Logs = new ArrayList<Logs>();
        if(Todoslos_Logs_A != null){
           Todoslos_Logs= Todoslos_Logs_A;
        }
        
        
        //Temporalmente Agrego 2 usuarios para pruebas
        
      
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        CreatePlayer = new javax.swing.JButton();
        LogIn = new javax.swing.JButton();
        Salir = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CreatePlayer.setBackground(new java.awt.Color(252, 236, 203));
        CreatePlayer.setFont(new java.awt.Font("NSimSun", 1, 24)); // NOI18N
        CreatePlayer.setText("CREATE PLAYER");
        CreatePlayer.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        CreatePlayer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CreatePlayer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CreatePlayerMouseClicked(evt);
            }
        });
        CreatePlayer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CreatePlayerActionPerformed(evt);
            }
        });
        jPanel1.add(CreatePlayer, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 170, 50));

        LogIn.setBackground(new java.awt.Color(252, 236, 203));
        LogIn.setFont(new java.awt.Font("NSimSun", 1, 24)); // NOI18N
        LogIn.setText("LOG IN");
        LogIn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        LogIn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        LogIn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogInMouseClicked(evt);
            }
        });
        LogIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogInActionPerformed(evt);
            }
        });
        jPanel1.add(LogIn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 170, 50));

        Salir.setBackground(new java.awt.Color(252, 236, 203));
        Salir.setFont(new java.awt.Font("NSimSun", 1, 24)); // NOI18N
        Salir.setText("SALIR");
        Salir.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Salir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SalirMouseClicked(evt);
            }
        });
        Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirActionPerformed(evt);
            }
        });
        jPanel1.add(Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 170, 50));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/plantillas/stratego.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void CreatePlayerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CreatePlayerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CreatePlayerActionPerformed

    private void LogInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogInActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LogInActionPerformed

    private void LogInMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogInMouseClicked
        //esto es para un nuevo jyframe login 
        Login L = new Login(Usuarios, this.Todoslos_Logs);
        L.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_LogInMouseClicked

    private void CreatePlayerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CreatePlayerMouseClicked
        //llega atributo porque nosotros le pusimos atributo a los jframe
        CrearJugador C = new CrearJugador(Usuarios, this.Todoslos_Logs);
        C.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_CreatePlayerMouseClicked

    private void SalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SalirMouseClicked
    System.exit(0);
    }//GEN-LAST:event_SalirMouseClicked

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SalirActionPerformed


    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MenuDeInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuDeInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuDeInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuDeInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //se pone null porque no conocemos el valor,no tiene ningun valor para mandar 
                new MenuDeInicio(null,null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CreatePlayer;
    private javax.swing.JButton LogIn;
    private javax.swing.JButton Salir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
