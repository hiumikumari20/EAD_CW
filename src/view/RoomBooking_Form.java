
package view;

import controller.DBConnection;
import view.Dashboard;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class RoomBooking_Form extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RoomBooking_Form.class.getName());

    /**
     * Creates new form Reservation
     */
    public RoomBooking_Form() {
        initComponents();
        this.pack();
        this.setLocationRelativeTo(null); //auto pack
        fillClientCombo(); //load client id
        loadBookingData(); 
        loadRoomNumbers();
    }
    private void fillClientCombo(){
        try{
            Connection con = DBConnection.getConnection();
            String sql = "SELECT customer_id FROM customer"; //read the customer id from the table
            PreparedStatement pstatement = con.prepareStatement(sql);
            ResultSet result = pstatement.executeQuery();
            
            clientIdCombo.removeAllItems();
            clientIdCombo.addItem("-Select ID-");
            
            while(result.next()){
               clientIdCombo.addItem(result.getString("customer_id"));
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error loading Clients: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }    
     public void loadRoomNumbers(){
        if(roomTypeCombo.getSelectedIndex() <= 0){
            roomNoCombo.removeAllItems();
            roomNoCombo.addItem("Select Room No");
            return;
        }
        String selectedType = roomNoCombo.getSelectedItem().toString();
        PreparedStatement pstatement = null;
        ResultSet result = null;
        Connection con = null;
        
        try{
           con = DBConnection.getConnection();
           
           String sql = "   SELECT room_no FROM room WHERE room_type = ? AND status = 'Available'";
           pstatement = con.prepareStatement(sql);
           pstatement.setString(1, selectedType);
           result = pstatement.executeQuery();
           
           roomNoCombo.removeAllItems();
           roomNoCombo.addItem("Select Room No");
           while(result.next()){
               roomNoCombo.addItem(result.getString("room_no"));
           }
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading Room Number: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        backBtn = new javax.swing.JButton();
        customerId = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        checkInDate = new com.toedter.calendar.JDateChooser();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        checkOutDate = new com.toedter.calendar.JDateChooser();
        bookIDBox = new javax.swing.JTextField();
        clientNameBox = new javax.swing.JTextField();
        clientIdCombo = new javax.swing.JComboBox<>();
        roomTypeCombo = new javax.swing.JComboBox<>();
        roomNoCombo = new javax.swing.JComboBox<>();
        bookBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        roomBookingDataTbl = new javax.swing.JTable();
        updateBtn = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Room Reservation");
        setBackground(new java.awt.Color(255, 255, 255));
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/Icon/logo.png")).getImage());
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(0, 51, 102));
        jPanel4.setForeground(new java.awt.Color(255, 255, 255));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Hotel Room Reservation Form");

        backBtn.setText("Back");
        backBtn.addActionListener(this::backBtnActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(backBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(86, 86, 86))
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

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 700, 60));

        customerId.setText("Client ID :");
        jPanel2.add(customerId, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 160, 60, 20));

        jLabel4.setText("Client Name : ");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 160, -1, 20));

        jLabel5.setText("Booking ID :");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, -1, 20));

        jLabel8.setText("Room No :");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 200, 70, 20));

        jLabel9.setText("Room Type :");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 200, -1, 20));
        jPanel2.add(checkInDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 240, 140, -1));

        jLabel1.setText("Check - In :");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 240, 70, 20));

        jLabel2.setText("Check-Out :");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 240, 70, 20));
        jPanel2.add(checkOutDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 240, 140, -1));

        bookIDBox.setEditable(false);
        jPanel2.add(bookIDBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 140, -1));
        jPanel2.add(clientNameBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 160, 140, -1));

        clientIdCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        clientIdCombo.addActionListener(this::clientIdComboActionPerformed);
        jPanel2.add(clientIdCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, 140, -1));

        roomTypeCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Single Room", "Double Room", "Family Room", "Luxury Room" }));
        roomTypeCombo.addActionListener(this::roomTypeComboActionPerformed);
        jPanel2.add(roomTypeCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 200, 140, -1));

        roomNoCombo.addActionListener(this::roomNoComboActionPerformed);
        jPanel2.add(roomNoCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 200, 140, -1));

        bookBtn.setBackground(new java.awt.Color(0, 51, 102));
        bookBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        bookBtn.setForeground(new java.awt.Color(255, 255, 255));
        bookBtn.setText("Reserve");
        bookBtn.addActionListener(this::bookBtnActionPerformed);
        jPanel2.add(bookBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(188, 280, -1, 30));

        deleteBtn.setBackground(new java.awt.Color(204, 0, 0));
        deleteBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        deleteBtn.setForeground(new java.awt.Color(255, 255, 255));
        deleteBtn.setText("Delete");
        deleteBtn.addActionListener(this::deleteBtnActionPerformed);
        jPanel2.add(deleteBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 430, 80, 30));

        clearBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        clearBtn.setText("Clear");
        clearBtn.addActionListener(this::clearBtnActionPerformed);
        jPanel2.add(clearBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 280, -1, 30));

        roomBookingDataTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Booking ID", "Client ID", "Client Name", "Room Type", "Room No", "Check-In", "Check-Out"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        roomBookingDataTbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                roomBookingDataTblMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(roomBookingDataTbl);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 330, 690, 160));

        updateBtn.setBackground(new java.awt.Color(0, 153, 0));
        updateBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        updateBtn.setForeground(new java.awt.Color(255, 255, 255));
        updateBtn.setText("Update");
        updateBtn.addActionListener(this::updateBtnActionPerformed);
        jPanel2.add(updateBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 380, 80, 30));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Next");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 280, -1, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 520));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void clientIdComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientIdComboActionPerformed
        // TODO add your handling code here:
        if(clientIdCombo.getSelectedItem() == null){
            return;
        }
        String selectedId = clientIdCombo.getSelectedItem().toString();
        
        if(selectedId.equals("-Select ID-")){
            clientNameBox.setText("");
            return;
        }
        try{
            Connection con = DBConnection.getConnection();
            String sql = "SELECT name FROM customer WHERE customer_id =?";
            PreparedStatement pstatement = con.prepareStatement(sql);
            pstatement.setInt(1, Integer.parseInt(selectedId));
            ResultSet result = pstatement.executeQuery();
            
            if(result.next()){
                clientNameBox.setText(result.getString("name")); //auto add the name in to the text field
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error fetching client name: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_clientIdComboActionPerformed

    private void roomTypeComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomTypeComboActionPerformed
        // TODO add your handling code here:
        String selectedType = roomTypeCombo.getSelectedItem().toString();
        
        try{
            Connection con = DBConnection.getConnection();
            //get room type and available rooms
            String sql = "SELECT room_no FROM room WHERE room_type = ? AND status = 'Available'";
            PreparedStatement pstatement = con.prepareStatement(sql);
            pstatement.setString(1, selectedType);
            ResultSet result = pstatement.executeQuery();
            
            roomNoCombo.removeAllItems();
            
            while(result.next()){
                roomNoCombo.addItem(result.getString("room_no"));
            }
            //if the page is empty pop up this message
            if(roomNoCombo.getItemCount() == 0){
                JOptionPane.showMessageDialog(null, "No Available rooms for this type!", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error loading rooms: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_roomTypeComboActionPerformed

    private void bookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bookBtnActionPerformed
        // TODO add your handling code here:
        //get the input data
        if(clientIdCombo.getSelectedItem() == null || roomNoCombo.getSelectedItem() == null || roomTypeCombo.getSelectedItem() == null){
            JOptionPane.showMessageDialog(null, "Please select all required fields", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String customerId = clientIdCombo.getSelectedItem().toString();
        if(roomNoCombo.getSelectedItem() == null){
            JOptionPane.showMessageDialog(null, "Pleaase select an available room Number." ,"Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String roomNo = roomNoCombo.getSelectedItem().toString();
        java.util.Date checkIn = checkInDate.getDate();
        java.util.Date checkOut = checkOutDate.getDate();
        String bookingId = bookIDBox.getText().trim(); //get the booking id
        
        //validation: check the textfields are empty or not
        if(customerId.equals("-Select ID-") || roomNo.isEmpty() || checkIn == null || checkOut == null){
            JOptionPane.showMessageDialog(null, "Please fill all fields and select a valid Customer and Room!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        //validation: check in and check out dates are cannot be before dates
        if(checkOut.before(checkIn)){
            JOptionPane.showMessageDialog(null, "Check-Out Date must be after Check-In Date.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try{
            Connection con = DBConnection.getConnection();
             //java dates conveert into the SQL dates
            java.sql.Date sqlCheckIn = new java.sql.Date(checkIn.getTime());
            java.sql.Date sqlCheckOut = new java.sql.Date(checkOut.getTime());
            
            //new reservation adding to the table
            String insertSql = "INSERT INTO room_booking (customer_id, room_no, check_in_Date, check_out_Date, status) VALUES (?, ?, ?, ?, 'Booked')";
            PreparedStatement pstatement = con.prepareStatement(insertSql);
            pstatement.setInt(1, Integer.parseInt(customerId));
            pstatement.setString(2, roomNo);
            pstatement.setDate(3, sqlCheckIn);
            pstatement.setDate(4, sqlCheckOut);
                
            int bookingSuccess = pstatement.executeUpdate();
                
            if(bookingSuccess > 0){
                String updateRoomSql = "UPDATE room SET status = 'Occupied' WHERE room_no = ?";
                PreparedStatement updatePst= con.prepareStatement(updateRoomSql);
                updatePst.setString(1, roomNo);
                updatePst.executeUpdate();
                
                JOptionPane.showMessageDialog(null, "Reserved Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE); 
                clearFields();
                loadBookingData();   
            }
            con.close();
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Booking Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_bookBtnActionPerformed

    private void roomBookingDataTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_roomBookingDataTblMouseClicked
        // TODO add your handling code here:
        int selectedRow = roomBookingDataTbl.getSelectedRow();
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel)roomBookingDataTbl.getModel();
        
        bookIDBox.setText(model.getValueAt(selectedRow,0).toString());
        clientIdCombo.setSelectedItem(model.getValueAt(selectedRow, 1).toString());
        clientNameBox.setText(model.getValueAt(selectedRow, 2).toString());
        roomTypeCombo.setSelectedItem(model.getValueAt(selectedRow, 3).toString());
        
        roomNoCombo.removeAllItems();
        roomNoCombo.addItem(model.getValueAt(selectedRow, 4).toString());
        roomNoCombo.setSelectedIndex(0);
        
        checkInDate.setDate((java.util.Date)model.getValueAt(selectedRow, 5));
        checkOutDate.setDate((java.util.Date)model.getValueAt(selectedRow, 6));
    }//GEN-LAST:event_roomBookingDataTblMouseClicked

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        // TODO add your handling code here:
        String bookingId = bookIDBox.getText().trim();
        
        if(bookingId.isEmpty()){
            JOptionPane.showMessageDialog(null, "Please select a reservation from the table to update.", "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String customerId = clientIdCombo.getSelectedItem().toString();
        String roomNo = roomNoCombo.getSelectedItem().toString();
        java.util.Date checkIn = checkInDate.getDate();
        java.util.Date checkOut = checkOutDate.getDate();
        
        if(customerId.equals("_Select ID-") || roomNo.isEmpty() || checkIn == null || checkOut == null){
            JOptionPane.showMessageDialog(null, "Please fill all fields before updateting.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try{
            Connection con = DBConnection.getConnection();
            java.sql.Date sqlCheckIn = new java.sql.Date(checkIn.getTime());
            java.sql.Date sqlCheckOut = new java.sql.Date(checkOut.getTime());
            
            //update query
            String updateSql = "UPDATE room_booking SET customer_id = ?, room_no = ?, check_in_Date = ?, check_out_Date = ? WHERE booking_id = ?";        
            PreparedStatement pstatement = con.prepareStatement(updateSql);
            pstatement.setInt(1, Integer.parseInt(customerId));
            pstatement.setString(2, roomNo);
            pstatement.setDate(3, sqlCheckIn);
            pstatement.setDate(4, sqlCheckOut);
            pstatement.setInt(5, Integer.parseInt(bookingId));
            
            int updateSuccess = pstatement.executeUpdate();
            
            if(updateSuccess > 0){
                JOptionPane.showMessageDialog(null, "Reservation Updated Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                loadBookingData();
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Update Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        // TODO add your handling code here:
        String bookingId = bookIDBox.getText().trim();
        String roomNo = roomNoCombo.getSelectedItem() != null ? roomNoCombo.getSelectedItem().toString() : "";
    
        if (bookingId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select a reservation from the table to delete!", "Selection Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
    
        // display the Confirmation message 
        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this reservation?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
    
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection con = DBConnection.getConnection();
            
                //erase the room booking data
                String deleteSql = "DELETE FROM room_booking WHERE booking_id = ?";
                PreparedStatement pstatement = con.prepareStatement(deleteSql);
                pstatement.setInt(1, Integer.parseInt(bookingId));
            
                int deleteSuccess = pstatement.executeUpdate();
            
                if (deleteSuccess > 0) {
                    // again room is available 
                    if (!roomNo.isEmpty()) {
                        String updateRoomSql = "UPDATE room SET status = 'Available' WHERE room_no = ?";
                        PreparedStatement updatePst = con.prepareStatement(updateRoomSql);
                        updatePst.setString(1, roomNo);
                        updatePst.executeUpdate();
                    }
                
                    JOptionPane.showMessageDialog(null, "Reservation Deleted Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                    loadBookingData();
                }
                con.close();
            }catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Delete Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void roomNoComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomNoComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_roomNoComboActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        // TODO add your handling code here:
        bookIDBox.setText("");
        clientNameBox.setText("");
        checkInDate.setDate(null);
        checkOutDate.setDate(null);
        
        clientIdCombo.setSelectedIndex(0);
        roomTypeCombo.setSelectedIndex(0);
        
        roomNoCombo.removeAllItems();
        roomNoCombo.setSelectedIndex(0);
        
        bookIDBox.requestFocus();
    }//GEN-LAST:event_clearBtnActionPerformed

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backBtnActionPerformed
        // TODO add your handling code here:
        Dashboard dash = new Dashboard();
        dash.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
       Service_Form service = new Service_Form();
       service.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed
    
    private void loadBookingData(){
        try{
            Connection con = DBConnection.getConnection();
            //join roombooking and customer table
            String sql = "SELECT b.booking_id, b.customer_id, c.name, r.room_type, b.room_no, b.check_in_date, b.check_out_date " + "FROM room_booking b " +
                         "JOIN customer c ON b.customer_id = c.customer_id " +
                         "JOIN room r ON b.room_no = r.room_no";
            
            PreparedStatement pstatement = con.prepareStatement(sql);
            ResultSet result = pstatement.executeQuery();
            
            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) roomBookingDataTbl.getModel();
            model.setRowCount(0);
            
            while(result.next()){
                //using array get the row data
                Object[] row ={
                    result.getInt("booking_id"),
                    result.getInt("customer_id"),
                    result.getString("name"),
                    result.getString("room_type"),
                    result.getString("room_no"),
                    result.getDate("check_in_date"),
                    result.getDate("check_out_date")
                };
                model.addRow(row); //add row to the table
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error loading table data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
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
        java.awt.EventQueue.invokeLater(() -> new RoomBooking_Form().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backBtn;
    private javax.swing.JButton bookBtn;
    private javax.swing.JTextField bookIDBox;
    private com.toedter.calendar.JDateChooser checkInDate;
    private com.toedter.calendar.JDateChooser checkOutDate;
    private javax.swing.JButton clearBtn;
    private javax.swing.JComboBox<String> clientIdCombo;
    private javax.swing.JTextField clientNameBox;
    private javax.swing.JLabel customerId;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable roomBookingDataTbl;
    private javax.swing.JComboBox<String> roomNoCombo;
    private javax.swing.JComboBox<String> roomTypeCombo;
    private javax.swing.JButton updateBtn;
    // End of variables declaration//GEN-END:variables

    private void clearFields() {
       if (clientIdCombo.getItemCount() > 0) {
            clientIdCombo.setSelectedIndex(0);
        }
        roomTypeCombo.setSelectedIndex(0);
        roomNoCombo.removeAllItems(); // remove the room type
    
        // remove the text fields data
        clientNameBox.setText("");
        bookIDBox.setText(""); // remove booking id
    
        // remove selected dates
        checkInDate.setDate(null);
        checkOutDate.setDate(null);
    
        //in table remove the selected row
        roomBookingDataTbl.clearSelection();
    }
}
