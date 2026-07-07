
package view;

import view.Customer_Form;
import view.Billing_Form;

public class Dashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Dashboard.class.getName());

    public Dashboard() {
        initComponents();
        
        this.pack();
        this.setLocationRelativeTo(null); //auto pack
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        room_booking_btn = new javax.swing.JButton();
        customer_form_btn = new javax.swing.JButton();
        manageRoomBtn = new javax.swing.JButton();
        serviceBtn = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        billingFormBtn = new javax.swing.JButton();
        logoutBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard");
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/Icon/logo.png")).getImage());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(300, 600));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        room_booking_btn.setFont(new java.awt.Font("Segoe UI Emoji", 3, 18)); // NOI18N
        room_booking_btn.setText("Room Booking");
        room_booking_btn.addActionListener(this::room_booking_btnActionPerformed);
        jPanel4.add(room_booking_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 180, 160, 40));

        customer_form_btn.setFont(new java.awt.Font("Segoe UI Emoji", 3, 18)); // NOI18N
        customer_form_btn.setText("Customer Registation");
        customer_form_btn.addActionListener(this::customer_form_btnActionPerformed);
        jPanel4.add(customer_form_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 220, 40));

        manageRoomBtn.setFont(new java.awt.Font("Segoe UI Emoji", 3, 18)); // NOI18N
        manageRoomBtn.setText("Manage Rooms");
        manageRoomBtn.addActionListener(this::manageRoomBtnActionPerformed);
        jPanel4.add(manageRoomBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 180, 160, 47));

        serviceBtn.setFont(new java.awt.Font("Segoe UI Emoji", 3, 18)); // NOI18N
        serviceBtn.setText("Other Services");
        serviceBtn.setActionCommand("Exit");
        serviceBtn.addActionListener(this::serviceBtnActionPerformed);
        jPanel4.add(serviceBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 250, 160, 40));

        jPanel3.setBackground(new java.awt.Color(0, 51, 102));
        jPanel3.setPreferredSize(new java.awt.Dimension(500, 100));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Grand Hotel Paradies");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(139, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(130, 130, 130))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jPanel4.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 640, 80));

        billingFormBtn.setFont(new java.awt.Font("Segoe UI Emoji", 3, 18)); // NOI18N
        billingFormBtn.setText("Billing Form");
        billingFormBtn.addActionListener(this::billingFormBtnActionPerformed);
        jPanel4.add(billingFormBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 250, 140, 40));

        logoutBtn.setFont(new java.awt.Font("Segoe UI Emoji", 3, 18)); // NOI18N
        logoutBtn.setText("Logout");
        logoutBtn.addActionListener(this::logoutBtnActionPerformed);
        jPanel4.add(logoutBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 310, 100, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/Dashboard.jpg"))); // NOI18N
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 740, 500));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, 750, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void room_booking_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_room_booking_btnActionPerformed
        // TODO add your handling code here:
        RoomBooking_Form reservation = new RoomBooking_Form();
        reservation.setVisible(true);
        reservation.pack();
        reservation.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_room_booking_btnActionPerformed

    private void manageRoomBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageRoomBtnActionPerformed
        // TODO add your handling code here:
        ManageRooms_Form manage = new ManageRooms_Form();
        manage.setVisible(true);
        manage.pack();
        manage.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_manageRoomBtnActionPerformed

    private void customer_form_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customer_form_btnActionPerformed
        // TODO add your handling code here:
        Customer_Form clientForm = new Customer_Form();
        clientForm.setVisible(true);
        clientForm.pack();
        clientForm.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_customer_form_btnActionPerformed

    private void serviceBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_serviceBtnActionPerformed
        // TODO add your handling code here:
        Service_Form service = new Service_Form();
        service.setVisible(true);
        service.pack();
        service.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_serviceBtnActionPerformed

    private void billingFormBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_billingFormBtnActionPerformed
        // TODO add your handling code here:
        Billing_Form billing = new Billing_Form();
        billing.setVisible(true);
        billing.pack();
        billing.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_billingFormBtnActionPerformed

    private void logoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutBtnActionPerformed
        // TODO add your handling code here:
        LoginForm login = new LoginForm();
        login.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_logoutBtnActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Dashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton billingFormBtn;
    private javax.swing.JButton customer_form_btn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JButton manageRoomBtn;
    private javax.swing.JButton room_booking_btn;
    private javax.swing.JButton serviceBtn;
    // End of variables declaration//GEN-END:variables

    
}

