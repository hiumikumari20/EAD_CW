
package view;

import controller.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class Billing_Form extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Billing_Form.class.getName());

    
    public Billing_Form() {
        initComponents();
        this.pack();
        this.setLocationRelativeTo(null);
        fillBookingCombo();
    }
    
    private void fillBookingCombo(){
        try{
            Connection con = DBConnection.getConnection();
            //stil booked rooms only getting
            String sql = "SELECT booking_id FROM room_booking WHERE status = 'Booked'";
            PreparedStatement pstatement = con.prepareStatement(sql);
            ResultSet result = pstatement.executeQuery();
            
            bookIDCombo.removeAllItems();
            bookIDCombo.addItem("Select Boooking ID");
            
            while(result.next()){
                bookIDCombo.addItem(result.getString("booking_id"));
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error loading Booking IDs: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        backBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        bookIDCombo = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        clientNameBox = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        roomNoBox = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        daysBox = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        roomChargersBox = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        totalBox = new javax.swing.JTextField();
        checkoutBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Checkout Form ");
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/Icon/logo.png")).getImage());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(0, 51, 102));
        jPanel4.setForeground(new java.awt.Color(255, 255, 255));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Checkout ");

        backBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        backBtn.setText("Back");
        backBtn.addActionListener(this::backBtnActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(backBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(169, 169, 169)
                .addComponent(jLabel7)
                .addContainerGap(283, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(backBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 30, 710, 60));

        jLabel1.setText("Booking ID :");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 180, 70, 20));

        bookIDCombo.addActionListener(this::bookIDComboActionPerformed);
        jPanel1.add(bookIDCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 170, 150, 30));

        jLabel2.setText("Client Name :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 230, 80, 20));
        jPanel1.add(clientNameBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, 150, 30));

        jLabel3.setText("Room No :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 70, 20));
        jPanel1.add(roomNoBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 270, 150, 30));

        jLabel4.setText("Days :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 40, 20));
        jPanel1.add(daysBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 170, 170, 30));

        jLabel5.setText("Room Charge :");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 220, 90, 20));
        jPanel1.add(roomChargersBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 220, 170, 30));

        jLabel6.setText("Total :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 270, 40, 20));
        jPanel1.add(totalBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 270, 170, 30));

        checkoutBtn.setBackground(new java.awt.Color(0, 51, 102));
        checkoutBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        checkoutBtn.setForeground(new java.awt.Color(255, 255, 255));
        checkoutBtn.setText("Check Out ");
        checkoutBtn.addActionListener(this::checkoutBtnActionPerformed);
        jPanel1.add(checkoutBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 320, 110, 30));

        clearBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        clearBtn.setText("Clear");
        clearBtn.addActionListener(this::clearBtnActionPerformed);
        jPanel1.add(clearBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 320, 80, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1009, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 522, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bookIDComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookIDComboActionPerformed
        // TODO add your handling code here:
        if(bookIDCombo.getSelectedItem() == null || bookIDCombo.getSelectedIndex() == 0){ //if book id empty then all the text fields are empty
            return;
        }
        
        String selectedBookingId = bookIDCombo.getSelectedItem().toString();
        try{
            Connection con = DBConnection.getConnection();
            //get booking details room days and the prices using JOIN 
            String sql = "SELECT b.check_in_date, b.check_out_date, b.room_no, c.name, r.price_per_night " +
             "FROM room_booking b " +
             "JOIN customer c ON b.customer_id = c.customer_id " +
             "JOIN room r ON b.room_no = r.room_no " +
             "WHERE b.booking_id = ?";
            PreparedStatement pstatement = con.prepareStatement(sql);
            pstatement.setInt(1,Integer.parseInt(selectedBookingId));
            ResultSet result = pstatement.executeQuery();
            
            if(result.next()){
                clientNameBox.setText(result.getString("name"));
                roomNoBox.setText(result.getString("room_no"));
                double pricePerDay = result.getDouble("price_per_night");
                roomChargersBox.setText(String.valueOf(pricePerDay));
                
                //calculation dates
                java.sql.Date checkIn = result.getDate("check_in_date");
                java.sql.Date checkOut = result.getDate("check_out_date");
                
                long differenceInTime = checkOut.getTime() - checkIn.getTime();
                long differenceInDays = (differenceInTime / (1000*60*60*24));
                
                if(differenceInDays == 0) differenceInDays = 1; //checkout in same day
                daysBox.setText(String.valueOf(differenceInDays));
                
                //calculate the final amount in to the text fields
                double totalBill = differenceInDays * pricePerDay;
               totalBox.setText(String.valueOf(totalBill));
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error booking Details: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_bookIDComboActionPerformed

    private void checkoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkoutBtnActionPerformed
        // TODO add your handling code here:
        if(bookIDCombo.getSelectedIndex() <= 0){
            JOptionPane.showMessageDialog(null, "Please select a valid Booking ID");
            return;
        }
        String bookingId = bookIDCombo.getSelectedItem().toString();
        String roomNo = roomNoBox.getText();
        int days = Integer.parseInt(daysBox.getText());
        double roomCharge = Double.parseDouble(roomChargersBox.getText());
        double grandTotal = Double.parseDouble(totalBox.getText());
        
        try{
            Connection con = DBConnection.getConnection();
            con.setAutoCommit(false); //auto_commit false for do the transaction more securely
            
            //add bills to the billing table
            String insertBill ="INSERT INTO billing (booking_id, total_days, room_charge, grand_total, bill_date) VALUES (?, ?, ?, ?, CURDATE())";
            PreparedStatement pstatementBill = con.prepareStatement(insertBill);
            pstatementBill.setInt(1, Integer.parseInt(bookingId));
            pstatementBill.setInt(2, days);
            pstatementBill.setDouble(3, roomCharge);
            pstatementBill.setDouble(4, grandTotal);
            pstatementBill.executeUpdate();
            
            //in room booking update the check out 
            String updateBooking = "UPDATE room_booking SET status = 'Checked-Out' WHERE booking_id = ?";
            PreparedStatement pstBook = con.prepareStatement(updateBooking);
            pstBook.setInt(1, Integer.parseInt(bookingId));
            pstBook.executeUpdate();
            
            //again rooms are available 
            String updateRoom = "UPDATE room SET status = 'Available' WHERE room_no = ?";
            PreparedStatement pstRoom = con.prepareStatement(updateRoom);
            pstRoom.setString(1, roomNo);
            pstRoom.executeUpdate();
            
            con.commit(); //if all the data is correct then save it.
            JOptionPane.showMessageDialog(null, "Checkout Successful! Bill is Ready.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            /*try{
                String reportPath = getClass().getResource("/reports/HotelBillReport.jasper").toExternalForm();
                java.util.Map<String, Object> parameters = new java.util.HashMap<String, Object>();
                parameters.put("p_main_booking_id", Integer.parseInt(bookingId));
                net.sf.jasperreports.engine.JasperReport jasperReport = net.sf.jasperreports.engine.JasperCompileManager.compileReport(reportPath);
                net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(jasperReport, parameters, con);
                net.sf.jasperreports.view.JasperViewer viewer  = new net.sf.jasperreports.view.JasperViewer(jasperPrint, false);
                viewer.setVisible(true);
            } catch(Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Auto Bill view Error: "+ e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }*/
            try {
                //get the jasper file 
                java.io.InputStream reportStream = getClass().getResourceAsStream("/reports/HotelBillReport.jasper");
    
                if (reportStream == null) {
                    JOptionPane.showMessageDialog(null, "jasper not found inside JAR!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                java.util.Map<String, Object> parameters = new java.util.HashMap <String, Object>();
                parameters.put("p_main_booking_id",Integer.parseInt(bookingId));
                net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(reportStream, parameters, con);
                net.sf.jasperreports.view.JasperViewer viewer = new net.sf.jasperreports.view.JasperViewer(jasperPrint, false);
                viewer.setVisible(true);

            } catch(Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Auto bill view Error : " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
            fillBookingCombo(); //refresh the list
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "checkout Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } 
            
            /*try{
                java.io.InputStream reportStream = getClass().getResourceAsStream("/reports/HotelBillReport.jrxml");
                if(reportStream == null){
                    throw new java.io.FileNotFoundException("HotelBillReport.jxml file not found in resources.");
                }
                java .util.Map<String, Object> parameters = new java.util.HashMap<String , Object>();
                parameters.put("p_main_booking_id", Integer.parseInt(bookingId));
                
                net.sf.jasperreports.engine.JasperReport jasperReport = net.sf.jasperreports.engine.JasperFillManager.compileReport(reportStream);
                net.sf.jasperreports.engine.JasperPrint jasperPrint = net.sf.jasperreports.engine.JasperFillManager.fillReport(jasperReport, parameters, con);
                net.sf.jasperreports.view.JasperViewer viewer = new net.sf.jasperreports.view.JasperViewer(jasperPrint, false);
                viewer.setVisible(true); 
            }catch(Exception e){
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Auto Bill view Error: "+ e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }*/
    }//GEN-LAST:event_checkoutBtnActionPerformed

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backBtnActionPerformed
        // TODO add your handling code here:
        Dashboard dash = new Dashboard();
        dash.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backBtnActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        // TODO add your handling code here:
        bookIDCombo.setSelectedIndex(0);
        
        clientNameBox.setText("");
        roomNoBox.setText("");
        daysBox.setText("");
        roomChargersBox.setText("");
        totalBox.setText("");
        
    }//GEN-LAST:event_clearBtnActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Billing_Form().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JComboBox<String> bookIDCombo;
    private javax.swing.JButton checkoutBtn;
    private javax.swing.JButton clearBtn;
    private javax.swing.JTextField clientNameBox;
    private javax.swing.JTextField daysBox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField roomChargersBox;
    private javax.swing.JTextField roomNoBox;
    private javax.swing.JTextField totalBox;
    // End of variables declaration//GEN-END:variables
}
