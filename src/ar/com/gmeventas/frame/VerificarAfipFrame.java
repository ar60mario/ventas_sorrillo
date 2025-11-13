package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.main.MainFrame;
import ar.com.gmeventas.services.ConfiguracionService;
import com.jacob.activeX.ActiveXComponent;
import com.jacob.com.Dispatch;
import com.jacob.com.LibraryLoader;
import com.jacob.com.Variant;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class VerificarAfipFrame extends javax.swing.JFrame {

    public VerificarAfipFrame() {
        initComponents();
        limpiarCampos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        verificarBtn = new javax.swing.JButton();
        volverBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        facturaATxt = new javax.swing.JTextField();
        facturaBTxt = new javax.swing.JTextField();
        notaCreditoATxt = new javax.swing.JTextField();
        notaCreditoBTxt = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        nroFcCenSyTxt = new javax.swing.JTextField();
        ajustarBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("VERIFICAR ACCESO AFIP");

        verificarBtn.setText("Verificar");
        verificarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                verificarBtnActionPerformed(evt);
            }
        });

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        jLabel1.setText("Ultimo Comprobante Factura C utilizado:");

        facturaATxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        facturaATxt.setText("FC A");

        facturaBTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        facturaBTxt.setText("FC B");

        notaCreditoATxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        notaCreditoATxt.setText("NC A");

        notaCreditoBTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        notaCreditoBTxt.setText("NC B");

        jLabel2.setText("Ultimo Comprobante Factura B utilizado:");

        jLabel3.setText("Ultimo Comprobante Nota Crédito C:");

        jLabel4.setText("Ultimo Comprobante Nota Crédito B:");

        nroFcCenSyTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        nroFcCenSyTxt.setText("FC C sy");

        ajustarBtn.setText("Ajustar");
        ajustarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ajustarBtnActionPerformed(evt);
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
                        .addComponent(verificarBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(volverBtn))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(notaCreditoBTxt)
                            .addComponent(notaCreditoATxt, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                            .addComponent(facturaBTxt)
                            .addComponent(facturaATxt))
                        .addGap(18, 18, 18)
                        .addComponent(nroFcCenSyTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                        .addComponent(ajustarBtn)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(facturaATxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nroFcCenSyTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ajustarBtn))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(facturaBTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(notaCreditoATxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(notaCreditoBTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(verificarBtn)
                    .addComponent(volverBtn))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();
    }//GEN-LAST:event_volverBtnActionPerformed

    private void verificarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_verificarBtnActionPerformed
        verificar();
    }//GEN-LAST:event_verificarBtnActionPerformed

    private void ajustarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ajustarBtnActionPerformed
        ajustar();
    }//GEN-LAST:event_ajustarBtnActionPerformed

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
            java.util.logging.Logger.getLogger(VerificarAfipFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VerificarAfipFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VerificarAfipFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VerificarAfipFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VerificarAfipFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ajustarBtn;
    private javax.swing.JTextField facturaATxt;
    private javax.swing.JTextField facturaBTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField notaCreditoATxt;
    private javax.swing.JTextField notaCreditoBTxt;
    private javax.swing.JTextField nroFcCenSyTxt;
    private javax.swing.JButton verificarBtn;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void volver() {
        MainFrame mf = new MainFrame();
        mf.setVisible(true);
        this.dispose();
    }

    private void verificar() {
        String userdir = "c:/ventasDaniela/crt";
        try {
            LibraryLoader.loadJacobLibrary();
            ActiveXComponent wsaa = new ActiveXComponent("WSAA");
            String wsdl = "https://wsaa.afip.gov.ar/ws/services/LoginCms";

            Dispatch.call(wsaa, "Autenticar",
                    new Variant("wsfe"),
                    new Variant(userdir + "/dany2024_a332ed1b47812e2.crt"),
                    new Variant(userdir + "/clave_privada_24249114800_202406170548.key"),
                    new Variant(wsdl));
            String excepcion = Dispatch.get(wsaa, "Excepcion").toString();
            System.out.println(excepcion);
//            JOptionPane.showMessageDialog(this, excepcion);
            String token = Dispatch.get(wsaa, "Token").toString();
            String sign = Dispatch.get(wsaa, "Sign").toString();
            ActiveXComponent wsfev1 = new ActiveXComponent("WSFEv1");
            Dispatch.put(wsfev1, "Cuit", new Variant("24249114800"));
            Dispatch.put(wsfev1, "Token", new Variant(token));
            Dispatch.put(wsfev1, "Sign", new Variant(sign));
            String cache = "";
            //https://wsaahomo.afip.gov.ar/ws/services/LoginCms?wsdl  HOMOLOGACION
            //wsdl = "https://wsaahomo.afip.gov.ar/ws/services/LoginCms?wsdl";
            wsdl = "https://servicios1.afip.gov.ar/wsfev1/service.asmx?WSDL"; // produccion
            Dispatch.call(wsfev1, "Conectar",
                    new Variant(cache),
                    new Variant(wsdl)
            );
//            JOptionPane.showMessageDialog(this, sign);
//            JOptionPane.showMessageDialog(this, token);
            String tipo_cbte = "1";
            tipo_cbte = "11"; //Factura C
            String pto_vta = "5"; // Sucursal declarada WS
            Variant ult = Dispatch.call(wsfev1, "CompUltimoAutorizado",
                    new Variant(tipo_cbte),
                    new Variant(pto_vta));
            excepcion = Dispatch.get(wsfev1, "Excepcion").toString();
//            JOptionPane.showMessageDialog(this, excepcion);
            facturaATxt.setText(ult.toString());
//            tipo_cbte = "11"; //Factura B
//            ult = Dispatch.call(wsfev1, "CompUltimoAutorizado",
//                    new Variant(tipo_cbte),
//                    new Variant(pto_vta));
//            excepcion = Dispatch.get(wsfev1, "Excepcion").toString();
//            facturaBTxt.setText(ult.toString());
            tipo_cbte = "13"; //Nc A
            ult = Dispatch.call(wsfev1, "CompUltimoAutorizado",
                    new Variant(tipo_cbte),
                    new Variant(pto_vta));
            excepcion = Dispatch.get(wsfev1, "Excepcion").toString();
            notaCreditoATxt.setText(ult.toString());
//            tipo_cbte = "8"; //Nc B
//            ult = Dispatch.call(wsfev1, "CompUltimoAutorizado",
//                    new Variant(tipo_cbte),
//                    new Variant(pto_vta));
//            excepcion = Dispatch.get(wsfev1, "Excepcion").toString();
//            notaCreditoBTxt.setText(ult.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
            e.printStackTrace();
            return;
        }
        Configuracion cfg;
        try {
            cfg = new ConfiguracionService().getFacturas(1L);
        } catch (Exception ex) {
            Logger.getLogger(VerificarAfipFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 267 - CONFIGURACION");
            return;
        }
        if (cfg != null) {
            String nroFacturaEnDb = cfg.getNumeroFacturaC().toString();
            nroFcCenSyTxt.setText(nroFacturaEnDb);
        } else {
            nroFcCenSyTxt.setText("0");
        }
    }

    private void limpiarCampos() {
        facturaATxt.setText("");
        nroFcCenSyTxt.setText("");
        facturaBTxt.setText("");
        notaCreditoATxt.setText("");
        notaCreditoBTxt.setText("");
        jLabel2.setVisible(false);
        jLabel4.setVisible(false);
        facturaBTxt.setVisible(false);
        notaCreditoBTxt.setVisible(false);
    }

    private void ajustar() {
        if (!facturaATxt.getText().isEmpty()) {
            Integer nro = Integer.valueOf(facturaATxt.getText());
            Configuracion cfg;
            try {
                cfg = new ConfiguracionService().getFacturas(1L);
            } catch (Exception ex) {
                Logger.getLogger(VerificarAfipFrame.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "ERROR 308 - CONFIGURACION");
                return;
            }
            cfg.setNumeroFacturaC(nro);
            try {
                new ConfiguracionService().updateConfiguracion(cfg);
            } catch (Exception ex) {
                Logger.getLogger(VerificarAfipFrame.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "ERROR 316 - CONFIGURACION");
                return;
            }
            JOptionPane.showMessageDialog(this, "PROCESO COMPLETADO");
            verificar();
        }
    }
}
