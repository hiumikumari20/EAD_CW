//GEN-LINE:variables
package view;
import controller.DBConnection;
import exception.InvalidQuantityException;
import view.Dashboard;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
public class Service_Form extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Service_Form.class.getName());

    /**
     * Creates new form Service_Form
     */
    public Service_Form() {
        initComponents();
        loadServices(); //load the services
        fillBookingCombo(); //load the booking id
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        bookid = new javax.swing.JLabel();
        service = new javax.swing.JLabel();
        price = new javax.swing.JLabel();
        qty = new javax.swing.JLabel();
        total = new javax.swing.JLabel();
        addBtn = new javax.swing.JButton();
        bookIDCombo = new javax.swing.JComboBox<>();
        serviceCombo = new javax.swing.JComboBox<>();
        priceBox = new javax.swing.JTextField();
        qtyBox = new javax.swing.JTextField();
        totalBox = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        backBtn1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Other Services");
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/Icon/logo.png")).getImage());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bookid.setText("Booking ID: ");
        jPanel1.add(bookid, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 180, -1, -1));

        service.setText("Services: ");
        jPanel1.add(service, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, -1, -1));

        price.setText("Price: ");
        jPanel1.add(price, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 280, -1, -1));

        qty.setText("Quantity: ");
        jPanel1.add(qty, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 240, 60, 20));

        total.setText("Total: ");
        jPanel1.add(total, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 280, 50, 20));

        addBtn.setBackground(new java.awt.Color(0, 51, 102));
        addBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addBtn.setForeground(new java.awt.Color(255, 255, 255));
        addBtn.setText("Add");
        addBtn.addActionListener(this::addBtnActionPerformed);
        jPanel1.add(addBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 80, 30));

        jPanel1.add(bookIDCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 180, 170, 30));

        serviceCombo.addActionListener(this::serviceComboActionPerformed);
        jPanel1.add(serviceCombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 230, 170, 30));
        jPanel1.add(priceBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 280, 100, 30));

        qtyBox.addActionListener(this::qtyBoxActionPerformed);
        jPanel1.add(qtyBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 230, 110, 30));
        jPanel1.add(totalBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 280, 110, 30));

        jPanel4.setBackground(new java.awt.Color(0, 51, 102));
        jPanel4.setForeground(new java.awt.Color(255, 255, 255));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Other Services ");

        backBtn1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        backBtn1.setText("Back");
        backBtn1.addActionListener(this::backBtn1ActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(backBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(142, 142, 142)
                .addComponent(jLabel7)
                .addContainerGap(227, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(backBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 30, 710, 60));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 915, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 552, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>                        

    public void loadServices(){
        PreparedStatement pstatement = null;
        ResultSet result = null;
        Connection con = null;
        
        try{
            con = DBConnection.getConnection();
            
            String sql = "SELECT service_name FROM service";
            pstatement = con.prepareStatement(sql);
            result = pstatement.executeQuery();
            
            serviceCombo.removeAllItems();
            serviceCombo.addItem("Select Service");
            
            int count =0;
            while(result.next()){
                serviceCombo.addItem(result.getString("service_name"));
                count++;
            }
            System.out.println("Totsl service loaded " + count);
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading service: " + e.getMessage(), "Database Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }finally{
            try{if(result != null)result.close();}catch(Exception e){}
            try{if(pstatement != null)pstatement.close();}catch(Exception e){}
            try{if(con != null)con.close();}catch(Exception e){}

        }
    }
    public void fillBookingCombo(){
        Connection con = null;
        PreparedStatement pstatement = null;
        ResultSet result = null;
        
        try{
            con = DBConnection.getConnection();
            //get all the booking_id checked in customers
            String sql = "SELECT booking_id FROM room_booking WHERE status = 'Booked'";
            pstatement = con.prepareStatement(sql);
            result = pstatement.executeQuery();
            
            bookIDCombo.removeAllItems();
            bookIDCombo.addItem("Select Booking ID"); //show the first message in the combo box
            
            while(result.next()){
                bookIDCombo.addItem(result.getString("booking_id"));
            }
        }catch (Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Combo Error: " +e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }finally{
            try{if(result != null) result.close();}catch(Exception e){}
            try{if(pstatement != null) pstatement.close();}catch(Exception e){}
            try{if(con != null) con.close();}catch(Exception e){}
        }
    }
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {                                       
        // TODO add your handling code here:
        if(bookIDCombo.getSelectedIndex() <= 0){
            JOptionPane.showMessageDialog(this, "Please select a valid Booking ID");
            return;
        }  
        if(serviceCombo.getSelectedIndex() <= 0){
            JOptionPane.showMessageDialog(this, "please select a Srvice");
            return;
        }
        if(qtyBox.getText().trim().isEmpty() || totalBox.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please enter valid quantity", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String bookingId = bookIDCombo.getSelectedItem().toString();
        String servicename = serviceCombo.getSelectedItem().toString();
        int qty = Integer.parseInt(qtyBox.getText().trim());
        double totalPrice = Double.parseDouble(totalBox.getText().trim());
        
        Connection con = null;
        PreparedStatement pstatementGetId = null;
        PreparedStatement pstatementInsert = null;
        ResultSet result = null;
        
        try{
            qty = Integer.parseInt(qtyBox.getText().trim());
            totalPrice = Double.parseDouble(totalBox.getText().trim());
            
            if(qty <= 0){
                throw new InvalidQuantityException("Quantity must be grater than zero!"); 
            }
       
            con = DBConnection.getConnection();
            
            String sqlGetId = "SELECT service_id FROM service WHERE service_name = ?";
            pstatementGetId = con.prepareStatement(sqlGetId);
            pstatementGetId.setString(1, servicename);
            result = pstatementGetId.executeQuery();
            
            int serviceId = 0;
            if(result.next()){
                serviceId = result.getInt("service_id");
            }
            String sqlInsert = "INSERT INTO booking_service (booking_id, service_id, qty, total_price, service_date) VALUES (?, ?, ?, ?, CURDATE())";
            pstatementInsert = con.prepareStatement(sqlInsert);
            pstatementInsert.setInt(1, Integer.parseInt(bookingId));
            pstatementInsert.setInt(2, serviceId);
            pstatementInsert.setInt(3, qty);
            pstatementInsert.setDouble(4, totalPrice);
        
            int rows = pstatementInsert.executeUpdate();
        
            if (rows > 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Service Added Successfully!", "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            
             // after save details clear the fields
                serviceCombo.setSelectedIndex(0);
                priceBox.setText("");
                qtyBox.setText("");
                totalBox.setText("");
            }
        }catch(InvalidQuantityException e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validate Error", JOptionPane.WARNING_MESSAGE);
        }catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error saving service: " + e.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        } finally {
            // close all the connection safely
            try { if(result != null) result.close(); } catch(Exception e){}
            try { if(pstatementGetId != null) pstatementGetId.close(); } catch(Exception e){}
            try { if(pstatementInsert != null) pstatementInsert.close(); } catch(Exception e){}
            try { if(con != null) con.close(); } catch(Exception e){}  
        }
    }                                      

    private void serviceComboActionPerformed(java.awt.event.ActionEvent evt) {                                             
        // TODO add your handling code here:
        if(serviceCombo.getSelectedIndex() <= 0){
            priceBox.setText("");
            qtyBox.setText("");
            totalBox.setText("");
            return;
        }
        String selectedService = serviceCombo.getSelectedItem().toString();
        try{
            Connection con = DBConnection.getConnection();
            String sql = "SELECT price FROM service WHERE service_name = ?";
            PreparedStatement pstatement = con.prepareStatement(sql);
            pstatement.setString(1, selectedService);
            ResultSet result = pstatement.executeQuery();
            
            if(result.next()){
                double price = result.getDouble("price");
                priceBox.setText(String.valueOf(price));
                
                qtyBox.setText("1");
                totalBox.setText(String.valueOf(price));
            }
            con.close();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Error fetching error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                            

    private void qtyBoxActionPerformed(java.awt.event.ActionEvent evt) {                                       
        // TODO add your handling code here:
        String qtyText = qtyBox.getText().trim();
        String priceText = priceBox.getText().trim();
        
        if(qtyText.isEmpty() || priceText.isBlank()){
            totalBox.setText("");
            return;
        }
        try{
            int qty = Integer.parseInt(qtyText);
            double price = Double.parseDouble(priceText);
            
            double total = price * qty;
            totalBox.setText(String.valueOf(total));
        }catch (NumberFormatException e){
            totalBox.setText("");
        }
    }                                      

    private void backBtn1ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        // TODO add your handling code here:
        Dashboard dash = new Dashboard();
        dash.setVisible(true);
        this.dispose();
    }                                        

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
        java.awt.EventQueue.invokeLater(() -> new Service_Form().setVisible(true));
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton addBtn;
    private javax.swing.JButton backBtn1;
    private javax.swing.JComboBox<String> bookIDCombo;
    private javax.swing.JLabel bookid;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel price;
    private javax.swing.JTextField priceBox;
    private javax.swing.JLabel qty;
    private javax.swing.JTextField qtyBox;
    private javax.swing.JLabel service;
    private javax.swing.JComboBox<String> serviceCombo;
    private javax.swing.JLabel total;
    private javax.swing.JTextField totalBox;
    // End of variables declaration                   
}
