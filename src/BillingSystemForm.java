import javax.swing.*;
public class BillingSystemForm extends javax.swing.JFrame {

    public BillingSystemForm() {    //initialize objects,instance variables 
      
        initComponents(); // Auto-generated 
        setTitle("Smart Billing System");
        setSize(900, 600);             
        setLocationRelativeTo(null);    
        setResizable(true);           
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jLabel1.setLayout(null);

        AdminLogin loginPanel = new AdminLogin();
        loginPanel.setBounds(500, 150, 300, 250); 
        jLabel1.add(loginPanel); 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Gemini_Generated_Image_mact5bmact5bmact.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new BillingSystemForm().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables

}
