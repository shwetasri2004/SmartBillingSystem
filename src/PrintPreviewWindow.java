import javax.swing.*;
import java.awt.*;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.FontFactory;
import java.sql.*;

public class PrintPreviewWindow extends javax.swing.JFrame {

    private JTextArea txtPreview;
    private JButton btnSavePDF, btnCancel;
    private String billText;

    public PrintPreviewWindow(String billText) {   //constructor
        this.billText = billText;
        initComponents();
        setupUI();         //set layout
    }

    private void setupUI() {
        setTitle("🧾 Bill Preview");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
       
        setSize(700, 500);  // compact height
        setLocationRelativeTo(null);
        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout(10, 10));

        //header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // invoice no.
        String billNo = "Invoice #" + (int) (Math.random() * 1000 + 100);
        JLabel lblInvoice = new JLabel(billNo);
        lblInvoice.setForeground(Color.WHITE);
        lblInvoice.setFont(new Font("Segoe UI", Font.BOLD, 12));

        // date
        String date = new SimpleDateFormat("dd MMM yyyy, HH:mm").format(new Date());
        JLabel lblDate = new JLabel(date);
        lblDate.setForeground(Color.WHITE);
        lblDate.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JLabel lblTitle = new JLabel("Sewa Chicken", JLabel.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));

        headerPanel.add(lblInvoice, BorderLayout.WEST);
        headerPanel.add(lblDate, BorderLayout.EAST);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        getContentPane().add(headerPanel, BorderLayout.NORTH);

        txtPreview = new JTextArea(billText);
        txtPreview.setEditable(false);
        txtPreview.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtPreview.setBackground(new Color(250, 250, 250));
        JScrollPane scrollPane = new JScrollPane(txtPreview);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        //footer
        JPanel footerPanel = new JPanel(new GridLayout(2, 1));
        footerPanel.setBackground(Color.WHITE);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel lblFooter1 = new JLabel("Email: abc@gmail.com | Phone: +1234567898");
        lblFooter1.setHorizontalAlignment(JLabel.CENTER);
        lblFooter1.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JLabel lblFooter2 = new JLabel("Website: www.sewachiken.com | Address: ABC-123");
        lblFooter2.setHorizontalAlignment(JLabel.CENTER);
        lblFooter2.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        footerPanel.add(lblFooter1);
        footerPanel.add(lblFooter2);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);

        btnSavePDF = new JButton("Save as PDF");
        btnSavePDF.setBackground(new Color(0, 153, 51));
        btnSavePDF.setForeground(Color.WHITE);
        btnSavePDF.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSavePDF.setFocusPainted(false);

        btnCancel = new JButton("Cancel");
        btnCancel.setBackground(new Color(204, 0, 0));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCancel.setFocusPainted(false);

        buttonPanel.add(btnSavePDF);
        buttonPanel.add(btnCancel);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(footerPanel, BorderLayout.CENTER);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        getContentPane().add(southPanel, BorderLayout.SOUTH);

        btnSavePDF.addActionListener(e -> saveAsPDF());
        btnCancel.addActionListener(e -> dispose());

        revalidate();
        repaint();
        
        
    }

    private void saveAsPDF() {
        try {
            JFileChooser fileChooser = new JFileChooser();    //user select where to save
            fileChooser.setDialogTitle("Save Bill as PDF");
            fileChooser.setSelectedFile(new java.io.File("Bill_" + System.currentTimeMillis() + ".pdf"));

            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                String filePath = fileChooser.getSelectedFile().getAbsolutePath();
                  if (!filePath.toLowerCase().endsWith(".pdf")) {
                filePath += ".pdf";
            }

                Document doc = new Document();             //represents the PDF file in memory
                PdfWriter.getInstance(doc, new FileOutputStream(filePath));
                doc.open();

                String date = new SimpleDateFormat("dd MMM yyyy, HH:mm").format(new Date());
                String billNo = "Invoice #" + (int) (Math.random() * 1000 + 100);

                // Header
                doc.add(new Paragraph(billNo + "                              " + date, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12)));
                doc.add(new Paragraph("Sewa Chicken", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18)));
                doc.add(new Paragraph("\n-------------------------------------------\n"));
                doc.add(new Paragraph(billText));
                doc.add(new Paragraph("\n-------------------------------------------\n"));
                doc.add(new Paragraph("Email: abc@gmail.com | Phone: +1234567898"));
                doc.add(new Paragraph("Website: www.sewachiken.com | Address: ABC-123"));

                doc.close();

                JOptionPane.showMessageDialog(this, " Bill saved successfully as:\n" + filePath);
                dispose();
                   // ====== SAVE TO DATABASE ======
            try (Connection con = DBConnection.getConnection()) {
                // 🔹 Extract total amount from bill text (optional)
                double total = 0.0;
                for (String line : billText.split("\n")) {
                    if (line.toLowerCase().contains("total")) {
                        String[] parts = line.split(":");
                        if (parts.length > 1) {
                            try {
                                total = Double.parseDouble(parts[1].replaceAll("[^0-9.]", "").trim());
                            } catch (Exception ignore) {}
                        }
                    }
                }

                // 🔹 Example: Customer name (first line “Customer: ...”)
                String customer = "Unknown";
                for (String line : billText.split("\n")) {
                    if (line.toLowerCase().contains("customer")) {
                        customer = line.split(":")[1].trim();
                        break;
                    }
                }

                String sql = "INSERT INTO bills (customer_name, bill_text, total_amount) VALUES (?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, customer);
                pst.setString(2, billText);
                pst.setDouble(3, total);
                pst.executeUpdate();
            } catch (Exception dbEx) {
                JOptionPane.showMessageDialog(this, "⚠ Error saving to database: " + dbEx.getMessage());
            }
 JOptionPane.showMessageDialog(this, "✅ Bill saved as PDF and stored in database!\n" + filePath);
            dispose();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, " Error saving PDF: " + ex.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

     public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new PrintPreviewWindow(
                    "Customer: Rahul\nProduct: Soap\nQty: 2\nAmount: ₹80\n\nTotal: ₹80"
            ).setVisible(true);
            
        });
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
