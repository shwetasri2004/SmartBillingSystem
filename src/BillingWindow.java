import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.*;

public class BillingWindow extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BillingWindow.class.getName());

    private JTextField txtCustomerName, txtContact, txtQuantity, txtAmount, txtTotal;
    private JComboBox<String> cmbProduct;
    private JTable tblItems;
    private DefaultTableModel model;
    private JButton btnAddItem, btnGenerateBill;

    public BillingWindow() {
        initComponents(); 
        setTitle("Smart Billing System");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(true);
        setupCustomUI(); 
        
    }
 
    private void setupCustomUI() {
        getContentPane().setLayout(null);
        getContentPane().setBackground(Color.WHITE );
 // getContentPane().setBackground(new Color(245, 245, 220));
       
      
JPanel headerPanel = new JPanel();
headerPanel.setBackground(new Color(248, 248, 248)); 
headerPanel.setBounds(0, 0, 900, 60);
headerPanel.setLayout(new BorderLayout());

JLabel titleLabel = new JLabel("Sewa Chicken", SwingConstants.CENTER);
titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
titleLabel.setForeground(Color.BLACK);

headerPanel.add(titleLabel, BorderLayout.CENTER);
getContentPane().add(headerPanel);

        JLabel lblName = new JLabel("Customer Name:");
        lblName.setBounds(30, 60, 120, 30);
        getContentPane().add(lblName);

        txtCustomerName = new JTextField();
        txtCustomerName.setBounds(150, 60, 200, 25);
        getContentPane().add(txtCustomerName);

        JLabel lblContact = new JLabel("Contact No:");
        lblContact.setBounds(30, 100, 120, 30);
        getContentPane().add(lblContact);

        txtContact = new JTextField();
        txtContact.setBounds(150, 100, 200, 25);
        getContentPane().add(txtContact);
        
        txtContact.addKeyListener(new java.awt.event.KeyAdapter() {
    @Override
    public void keyTyped(java.awt.event.KeyEvent evt) {
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) || txtContact.getText().length() >= 10) {
            evt.consume(); // ignore invalid input
        }
    }
});

        JLabel lblProduct = new JLabel("Product:");
        lblProduct.setBounds(30, 140, 120, 30);
        getContentPane().add(lblProduct);

        cmbProduct = new JComboBox<>(new String[]{"Select Product", "Saare", "Salwar-Suit", "Chicken Kurti", "Lahenga", "Frock-Suit"});
        cmbProduct.setBounds(150, 140, 200, 25);
        getContentPane().add(cmbProduct);

        JLabel lblQty = new JLabel("Quantity:");
        lblQty.setBounds(30, 180, 120, 30);
        getContentPane().add(lblQty);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(150, 180, 200, 25);
        getContentPane().add(txtQuantity);

        JLabel lblAmt = new JLabel("Amount:");
        lblAmt.setBounds(30, 220, 120, 30);
        getContentPane().add(lblAmt);

        txtAmount = new JTextField();
        txtAmount.setBounds(150, 220, 200, 25);
        getContentPane().add(txtAmount);

        btnAddItem = new JButton("Add Item");
        btnAddItem.setBounds(150, 260, 100, 30);
        getContentPane().add(btnAddItem);

        model = new DefaultTableModel(new Object[]{"Product", "Quantity", "Amount"}, 0);
        tblItems = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tblItems);
        scrollPane.setBounds(400, 60, 460, 300);
        getContentPane().add(scrollPane);

        JLabel lblTotal = new JLabel("Total Amount:");
        lblTotal.setBounds(420, 380, 120, 30);
        getContentPane().add(lblTotal);

        txtTotal = new JTextField();
        txtTotal.setBounds(520, 380, 120, 25);
        txtTotal.setEditable(false);
        getContentPane().add(txtTotal);

        btnGenerateBill = new JButton("Generate Bill");
        btnGenerateBill.setBounds(660, 380, 150, 30);
        getContentPane().add(btnGenerateBill);

        // Actions
        btnAddItem.addActionListener(e -> addItem());
        btnGenerateBill.addActionListener(e -> showPrintPreview());
    }

    // Add item to table
    private void addItem() {
        try {
            String product = (String) cmbProduct.getSelectedItem();
            if (product.equals("Select Product")) {                      // select actual product
                JOptionPane.showMessageDialog(this, "Select a product!");
                return;
            }

            int qty = Integer.parseInt(txtQuantity.getText());
            double amt = Double.parseDouble(txtAmount.getText());
            double total = qty * amt;

            model.addRow(new Object[]{product, qty, total});    //add new item into table
            updateTotal();

            txtQuantity.setText("");         
            txtAmount.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    // Update total
    private void updateTotal() {
        double total = 0;  //variable
        for (int i = 0; i < model.getRowCount(); i++) {    //model.getRowCount() row btayega
            total += (double) model.getValueAt(i, 2);
        }
        txtTotal.setText(String.valueOf(total));  //convert double to string
    }

    //  Print Preview window
    private void showPrintPreview() {
        if (model.getRowCount() == 0) {            //if empty
            JOptionPane.showMessageDialog(this, "Please add some items first!");
            return;
        }

        StringBuilder bill = new StringBuilder();
        String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        String billNo = "INV-" + System.currentTimeMillis();

        bill.append("🧾 Sewa Chicken\n");
        bill.append("Invoice No: ").append(billNo).append("\n");
        bill.append("Date: ").append(date).append("\n");
        bill.append("Customer: ").append(txtCustomerName.getText()).append("\n");
        bill.append("Contact: ").append(txtContact.getText()).append("\n");
        bill.append("--------------------------------------------\n");
        bill.append(String.format("%-15s %-10s %-10s\n", "Product", "Qty", "Amount"));
        bill.append("--------------------------------------------\n");

        for (int i = 0; i < model.getRowCount(); i++) {
            bill.append(String.format("%-15s %-10s %-10s\n",
                    model.getValueAt(i, 0).toString(),
                    model.getValueAt(i, 1).toString(),
                    model.getValueAt(i, 2).toString()));
        }

        bill.append("--------------------------------------------\n");
        bill.append("Total Amount: Rs. ").append(txtTotal.getText()).append("\n");
        bill.append("Thank you for shopping with us!\n");

        // Open preview window
        PrintPreviewWindow preview = new PrintPreviewWindow(bill.toString());
        preview.setVisible(true);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Gemini_Generated_Image_sif7posif7posif7.png"))); // NOI18N
        jLabel1.setText("jLabel1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1092, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(408, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new BillingWindow().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
