package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.ConfiguracionTop;
import ar.com.gmeventas.main.Main2Frame;
import ar.com.gmeventas.services.ConfiguracionTopService;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class ModificarConfiguracionTopFrame extends javax.swing.JFrame {

    private DecimalFormat df = new DecimalFormat("#0.00");
    private ConfiguracionTop ct = null;

    public ModificarConfiguracionTopFrame() {
        initComponents();
        mostrarMaximo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        maximoTxt = new javax.swing.JTextField();
        grabarBtn = new javax.swing.JButton();
        volverBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        rutaTxt = new javax.swing.JTextField();
        modificarRutaImpresoraBtn = new javax.swing.JButton();
        verRutaImpresoraBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("CONFIGURACION MAXIMO Y RUTA IMPRESORA");

        jLabel1.setText("Importe Máximo de Factura:");

        maximoTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        maximoTxt.setText("MAXIMO");

        grabarBtn.setText("Grabar Máximo");
        grabarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grabarBtnActionPerformed(evt);
            }
        });

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        jLabel2.setText("Ruta Impresora:");

        rutaTxt.setText("RUTA IMPRESORA");

        modificarRutaImpresoraBtn.setText("Modificar Ruta Impresora");
        modificarRutaImpresoraBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modificarRutaImpresoraBtnActionPerformed(evt);
            }
        });

        verRutaImpresoraBtn.setText("Ver Ruta Impresora");
        verRutaImpresoraBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                verRutaImpresoraBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(maximoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(grabarBtn)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(volverBtn))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(verRutaImpresoraBtn)
                                .addGap(18, 18, 18)
                                .addComponent(modificarRutaImpresoraBtn)
                                .addGap(0, 140, Short.MAX_VALUE))
                            .addComponent(rutaTxt))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(maximoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(grabarBtn))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(rutaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(modificarRutaImpresoraBtn)
                    .addComponent(verRutaImpresoraBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(volverBtn)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void grabarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grabarBtnActionPerformed
        grabar();
    }//GEN-LAST:event_grabarBtnActionPerformed

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();
    }//GEN-LAST:event_volverBtnActionPerformed

    private void modificarRutaImpresoraBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarRutaImpresoraBtnActionPerformed
        String rutaConfig = "c:/ventas/txt_folder/parametrosPrn.txt";
        JFileChooser selector = new JFileChooser();
        selector.showOpenDialog(this);
        File archivo = selector.getSelectedFile();
        String ruta1 = archivo.getAbsolutePath();
        int largo = ruta1.length();
        String ruta2 = ruta1.substring(0, largo - 9);
//        System.out.println(ruta1);
//        System.out.println(ruta2);
//        System.exit(0);
        if (archivo != null) {
            int a = JOptionPane.showConfirmDialog(this, "Confirma esta ruta?" + ruta2, "Atención",
                    JOptionPane.YES_NO_OPTION);
            if (a == 0) {
                File arch2 = new File(rutaConfig);
                arch2.delete();
                grabarNuevaRuta(ruta1, ruta2, rutaConfig);
            }
        }
        rutaTxt.setText(ruta2);
    }//GEN-LAST:event_modificarRutaImpresoraBtnActionPerformed

    private void verRutaImpresoraBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_verRutaImpresoraBtnActionPerformed
        Integer opc = 0;
        String rutaConfig = "c:/ventas/txt_folder/parametrosPrn.txt";
        FileReader fr1 = null;
        try {
            fr1 = new FileReader(rutaConfig);
        } catch (FileNotFoundException ex) {
            opc = 1;
            JOptionPane.showMessageDialog(this, "CREANDO UBICACION");
        }
        if (opc == 1) {
            FileWriter fr2 = null;
            try {
                fr2 = new FileWriter(rutaConfig);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "ERROR 189 - CONFIGURACION");
            }
        } else {
            String rutaPrn1 = "";
            String rutaPrn2 = "";
            BufferedReader br = new BufferedReader(fr1);
            try {
                rutaPrn1 = br.readLine();
                rutaPrn2 = br.readLine();
            } catch (IOException ex) {
//            Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "MODIFIQUE RUTA NO DEFINIDA TODAVIA");
                return;
            }
            try {
                fr1.close();
            } catch (IOException ex) {
                Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "ERROR 226 - PARAMETROS");
                return;
            }
            rutaTxt.setText(rutaPrn2);
        }
    }//GEN-LAST:event_verRutaImpresoraBtnActionPerformed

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
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ModificarConfiguracionTopFrame().setVisible(true);
            }
        });
    }

    private void mostrarMaximo() {
        ct = null;
        try {
            ct = new ConfiguracionTopService().getConfigTopById(1);
        } catch (Exception ex) {
            Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 179 - CONFIGURACION");
            return;
        }
        maximoTxt.setText(df.format(ct.getImporteMaximo()));
        rutaTxt.setText("");
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton grabarBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField maximoTxt;
    private javax.swing.JButton modificarRutaImpresoraBtn;
    private javax.swing.JTextField rutaTxt;
    private javax.swing.JButton verRutaImpresoraBtn;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void grabar() {
        Double importe = Double.valueOf(maximoTxt.getText().replace(",", "."));
        ct.setImporteMaximo(importe);
        try {
            new ConfiguracionTopService().updateConfigTop(ct);
            JOptionPane.showMessageDialog(this, "GRABADO OK");
        } catch (Exception ex) {
            return;
        }
        volver();
    }

    private void volver() {
        Main2Frame mf = new Main2Frame();
        mf.setVisible(true);
        this.dispose();
    }

    private void grabarNuevaRuta(String ruta1, String ruta2, String rutaConfig) {
        FileWriter fr2 = null;
        try {
            fr2 = new FileWriter(rutaConfig);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "ERROR 189 - CONFIGURACION");
            return;
        }
        try {
            fr2.write(ruta1);
            fr2.write("\n");
            fr2.write(ruta2);
        } catch (IOException ex) {
            Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        try {
            fr2.close();
        } catch (IOException ex) {
            Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 226 - PARAMETROS");
            return;
        }
        rutaTxt.setText(ruta2);
    }

}
