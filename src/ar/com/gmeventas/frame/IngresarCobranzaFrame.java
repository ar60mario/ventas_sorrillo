package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.CuentaCorrienteCliente;
import ar.com.gmeventas.entities.Recibo;
import ar.com.gmeventas.entities.TipoDePago;
import ar.com.gmeventas.services.CobranzaService;
import ar.com.gmeventas.services.ConfiguracionService;
import ar.com.gmeventas.services.TipoDePagoService;
import ar.com.gmeventas.util.UtilCuentas;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class IngresarCobranzaFrame extends javax.swing.JFrame {

    private final Cliente cliente;
    private final DecimalFormat df = new DecimalFormat("#0.00");
    private List<TipoDePago> tipos;
    private final Integer opc;

    /**
     * @param cliente
     * @param opc
     */
    public IngresarCobranzaFrame(Cliente cliente, Integer opc) {
        initComponents();
        
        this.cliente = cliente;
        this.opc = opc;
        llenarFrame();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        nombreTxt = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        saldoTxt = new javax.swing.JTextField();
        combo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        importeTxt = new javax.swing.JTextField();
        ingresarPagoBtn = new javax.swing.JButton();
        cancelarBtn = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        combo1 = new javax.swing.JComboBox<>();
        combo2 = new javax.swing.JComboBox<>();
        combo3 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        importe3Txt = new javax.swing.JTextField();
        importe1Txt = new javax.swing.JTextField();
        importe2Txt = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        saldoFinalTxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("INGRESO DE COBRANZA");

        jLabel1.setText("Cliente:");

        nombreTxt.setText("NOMBRE");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel2.setText("SALDO ANTERIOR:");

        saldoTxt.setBackground(new java.awt.Color(255, 255, 204));
        saldoTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        saldoTxt.setText("SALDO");

        combo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboActionPerformed(evt);
            }
        });
        combo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                comboKeyPressed(evt);
            }
        });

        jLabel3.setText("Forma de Pago Efectivo:");

        jLabel4.setText("Importe:");

        importeTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        importeTxt.setText("IMPORTE");
        importeTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                importeTxtKeyPressed(evt);
            }
        });

        ingresarPagoBtn.setText("Ingresar Pago");
        ingresarPagoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ingresarPagoBtnActionPerformed(evt);
            }
        });
        ingresarPagoBtn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ingresarPagoBtnKeyPressed(evt);
            }
        });

        cancelarBtn.setText("Cancelar");
        cancelarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelarBtnActionPerformed(evt);
            }
        });

        jLabel5.setText("Forma Pago Tarj. Débito:");

        jLabel6.setText("Forma Pago Mercado Pago:");

        jLabel7.setText("Forma Pago Transferencia:");

        combo1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo1ActionPerformed(evt);
            }
        });
        combo1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                combo1KeyPressed(evt);
            }
        });

        combo2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo2ActionPerformed(evt);
            }
        });
        combo2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                combo2KeyPressed(evt);
            }
        });

        combo3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo3ActionPerformed(evt);
            }
        });
        combo3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                combo3KeyPressed(evt);
            }
        });

        jLabel8.setText("Importe1:");

        jLabel9.setText("Importe2:");

        jLabel10.setText("Importe3:");

        importe3Txt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        importe3Txt.setText("IMPORTE 3");
        importe3Txt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                importe3TxtKeyPressed(evt);
            }
        });

        importe1Txt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        importe1Txt.setText("IMPORTE 1");
        importe1Txt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                importe1TxtKeyPressed(evt);
            }
        });

        importe2Txt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        importe2Txt.setText("IMPORTE 2");
        importe2Txt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                importe2TxtKeyPressed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel11.setText("SALDO:");

        saldoFinalTxt.setBackground(new java.awt.Color(153, 255, 255));
        saldoFinalTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        saldoFinalTxt.setText("SALDO");

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addComponent(ingresarPagoBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cancelarBtn))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(nombreTxt))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(saldoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel6)
                                .addComponent(jLabel7)
                                .addGroup(panelLayout.createSequentialGroup()
                                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel11)
                                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel5)))
                                    .addGap(18, 18, 18)
                                    .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(combo3, 0, 205, Short.MAX_VALUE)
                                            .addComponent(combo2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(combo1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(combo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(saldoFinalTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(18, 18, 18)
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(18, 18, 18)
                                .addComponent(importe3Txt))
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(18, 18, 18)
                                .addComponent(importe2Txt))
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                                .addComponent(importeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(18, 18, 18)
                                .addComponent(importe1Txt)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(nombreTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(saldoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(combo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(importeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(combo1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(importe1Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(combo2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(importe2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(combo3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(importe3Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(saldoFinalTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 66, Short.MAX_VALUE)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ingresarPagoBtn)
                    .addComponent(cancelarBtn))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 11, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void comboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboActionPerformed
        int row = combo.getSelectedIndex();
        if (row > 0) {
            importeTxt.requestFocus();
        }
    }//GEN-LAST:event_comboActionPerformed

    private void cancelarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelarBtnActionPerformed
        String codCli = cliente.getCodigo();
        if (codCli.equals("1")) {
            System.out.println(saldoFinalTxt.getText());
            Double tst_saldo = Double.valueOf(saldoFinalTxt.getText().replace(",", "."));
            System.out.println(tst_saldo);
            if (tst_saldo > 0.0) {
                JOptionPane.showMessageDialog(this, "CONSUMIDOR FINAL DEBE DEJAR SALDO EN CERO_1");
                importeTxt.requestFocus();
                return;
            }
            if (tst_saldo < 0.0) {
                JOptionPane.showMessageDialog(this, "CONSUMIDOR FINAL DEBE DEJAR SALDO EN CERO_2");
                importeTxt.requestFocus();
                return;
            }
            volver();
        } else {
            volver();
        }
    }//GEN-LAST:event_cancelarBtnActionPerformed

    private void ingresarPagoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ingresarPagoBtnActionPerformed
        calcular(2);
        String codCli = cliente.getCodigo();
        Double tst_saldo = Double.valueOf(saldoFinalTxt.getText().replace(",", "."));
        if (codCli.equals("1")) {
            if (tst_saldo > 0.0) {
                JOptionPane.showMessageDialog(this, "CONSUMIDOR FINAL DEBE DEJAR SALDO EN CERO_1");
                importeTxt.requestFocus();
                importeTxt.selectAll();
                return;
            }
            if (tst_saldo < 0.0) {
                JOptionPane.showMessageDialog(this, "CONSUMIDOR FINAL DEBE DEJAR SALDO EN CERO_2");
                importeTxt.requestFocus();
                importeTxt.selectAll();
                return;
            }
        }

        int row = combo.getSelectedIndex() - 1;
        int row1 = combo1.getSelectedIndex() - 1;
        int row2 = combo2.getSelectedIndex() - 1;
        int row3 = combo3.getSelectedIndex() - 1;

        TipoDePago tipoDePago = tipos.get(row);
        TipoDePago tipoDePago1 = tipos.get(row1);
        TipoDePago tipoDePago2 = tipos.get(row2);
        TipoDePago tipoDePago3 = tipos.get(row3);

        Long id_cfg = 1l;
        Recibo rc = new Recibo();
        Configuracion cfg;
        CuentaCorrienteCliente ccc = new CuentaCorrienteCliente();
        try {
            cfg = new ConfiguracionService().getFacturas(id_cfg);
        } catch (Exception ex) {
            Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 187 - CONFIGURACION");
            return;
        }
        Integer nroRecibo = cfg.getNumeroRecibo() + 1;
        cfg.setNumeroRecibo(nroRecibo);
        Double saldoCliente = cliente.getSaldo();
        Double importe = Double.valueOf(importeTxt.getText().replace(",", "."));
        Double importe1 = Double.valueOf(importe1Txt.getText().replace(",", "."));
        Double importe2 = Double.valueOf(importe2Txt.getText().replace(",", "."));
        Double importe3 = Double.valueOf(importe3Txt.getText().replace(",", "."));
        saldoCliente -= importe;
        saldoCliente = UtilCuentas.getRedondearDouble(saldoCliente);
        saldoCliente -= importe1;
        saldoCliente = UtilCuentas.getRedondearDouble(saldoCliente);
        saldoCliente -= importe2;
        saldoCliente = UtilCuentas.getRedondearDouble(saldoCliente);
        saldoCliente -= importe3;
        saldoCliente = UtilCuentas.getRedondearDouble(saldoCliente);
        cliente.setSaldo(saldoCliente);
        Double total = importe
                + importe1
                + importe2
                + importe3;
        total = UtilCuentas.getRedondearDouble(total);
        rc.setCliente(cliente);
        rc.setFecha(new Date());
        rc.setImporte(importe);
        rc.setImporte1(importe1);
        rc.setImporte2(importe2);
        rc.setImporte3(importe3);
        rc.setNumero(nroRecibo);
        rc.setTipoDePago(tipoDePago);
        if (importe1 > 0.0) {
            rc.setTipoDePago1(tipoDePago1);
        }
        if (importe2 > 0.0) {
            rc.setTipoDePago2(tipoDePago2);
        }
        if (importe3 > 0.0) {
            rc.setTipoDePago3(tipoDePago3);
        }
        ccc.setCliente(cliente);
        ccc.setRecibo(rc);
        ccc.setDebe(0.00);
        ccc.setHaber(total);
        ccc.setFecha(new Date());
        ccc.setSaldo(saldoCliente);
        ccc.setTipoComprobante("RC");
        try {
            Integer resultado = new CobranzaService().grabarReciboCompleto(rc, cliente, ccc, cfg);
        } catch (Exception ex) {
            Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 218 - REGISTRANDO COBRANZA");
            return;
        }
        JOptionPane.showMessageDialog(this, "PAGO APLICADO");
        volver();
    }//GEN-LAST:event_ingresarPagoBtnActionPerformed

    private void importeTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_importeTxtKeyPressed
        if (evt.getKeyCode() == 10) {
            calcular(2);
            importe1Txt.requestFocus();
            importe1Txt.selectAll();
//            combo1.addFocusListener(null);
//            combo1.showPopup();
        }
    }//GEN-LAST:event_importeTxtKeyPressed

    private void combo1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_combo1KeyPressed
        int row1 = combo1.getSelectedIndex();
        if (row1 > 0) {
            if (evt.getKeyCode() == 10) {
                importe1Txt.requestFocus();
            }
        }
    }//GEN-LAST:event_combo1KeyPressed

    private void combo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo1ActionPerformed
        int row1 = combo1.getSelectedIndex();
        if (row1 > 0) {
            if (evt.getModifiers() == 16) {
                importe1Txt.requestFocus();
            }
        }
    }//GEN-LAST:event_combo1ActionPerformed

    private void importe1TxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_importe1TxtKeyPressed
        if (evt.getKeyCode() == 10) {
            if (!importe1Txt.getText().isEmpty()) {
                calcular(2);
                importe2Txt.requestFocus();
                importe2Txt.selectAll();
//                combo2.addFocusListener(null);
//                combo2.showPopup();
            }
        }
    }//GEN-LAST:event_importe1TxtKeyPressed

    private void importe2TxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_importe2TxtKeyPressed
        if (evt.getKeyCode() == 10) {
            if (!importe2Txt.getText().isEmpty()) {
                calcular(2);
                importe3Txt.requestFocus();
                importe3Txt.selectAll();
//                combo2.addFocusListener(null);
//                combo2.showPopup();
            }
        }
    }//GEN-LAST:event_importe2TxtKeyPressed

    private void importe3TxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_importe3TxtKeyPressed
        if (evt.getKeyCode() == 10) {
            calcular(2);
        }
    }//GEN-LAST:event_importe3TxtKeyPressed

    private void combo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo2ActionPerformed
        int row2 = combo2.getSelectedIndex();
        if (row2 > 0) {
            if (evt.getModifiers() == 16) {
                importe2Txt.requestFocus();
                importe2Txt.selectAll();
            }
        }
    }//GEN-LAST:event_combo2ActionPerformed

    private void combo3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo3ActionPerformed
        int row3 = combo3.getSelectedIndex();
        if (row3 > 0) {
            if (evt.getModifiers() == 16) {
                importe3Txt.requestFocus();
            }
        }
    }//GEN-LAST:event_combo3ActionPerformed

    private void comboKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_comboKeyPressed
        int row = combo.getSelectedIndex();
        if (evt.getKeyCode() == 10) {
            if (row > 0) {
                importeTxt.requestFocus();
            }
        }
    }//GEN-LAST:event_comboKeyPressed

    private void combo2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_combo2KeyPressed
        int row2 = combo2.getSelectedIndex();
        if (evt.getKeyCode() == 10) {
            if (row2 > 0) {
                importe2Txt.requestFocus();
            }
        }
    }//GEN-LAST:event_combo2KeyPressed

    private void combo3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_combo3KeyPressed
        int row3 = combo3.getSelectedIndex();
        if (evt.getKeyCode() == 10) {
            if (row3 > 0) {
                importe3Txt.requestFocus();
            }
        }
    }//GEN-LAST:event_combo3KeyPressed

    private void ingresarPagoBtnKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ingresarPagoBtnKeyPressed
        if (evt.getKeyCode() == 10) {
            calcular(2);
            String codCli = cliente.getCodigo();
            System.out.println(saldoFinalTxt.getText());
            Double tst_saldo = Double.valueOf(saldoFinalTxt.getText().replace(",", "."));
            System.out.println(tst_saldo);
            if (codCli.equals("1")) {
                if (tst_saldo > 0.0) {
                    JOptionPane.showMessageDialog(this, "CONSUMIDOR FINAL DEBE DEJAR SALDO EN CERO_1");
                    importeTxt.requestFocus();
                    importeTxt.selectAll();
                    return;
                }
                if (tst_saldo < 0.0) {
                    JOptionPane.showMessageDialog(this, "CONSUMIDOR FINAL DEBE DEJAR SALDO EN CERO_2");
                    importeTxt.requestFocus();
                    importeTxt.selectAll();
                    return;
                }
            }

            int row = combo.getSelectedIndex() - 1;
            int row1 = combo1.getSelectedIndex() - 1;
            int row2 = combo2.getSelectedIndex() - 1;
            int row3 = combo3.getSelectedIndex() - 1;

            TipoDePago tipoDePago = tipos.get(row);
            TipoDePago tipoDePago1 = tipos.get(row1);
            TipoDePago tipoDePago2 = tipos.get(row2);
            TipoDePago tipoDePago3 = tipos.get(row3);

            Long id_cfg = 1l;
            Recibo rc = new Recibo();
            Configuracion cfg;
            CuentaCorrienteCliente ccc = new CuentaCorrienteCliente();
            try {
                cfg = new ConfiguracionService().getFacturas(id_cfg);
            } catch (Exception ex) {
                Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "ERROR 187 - CONFIGURACION");
                return;
            }
            Integer nroRecibo = cfg.getNumeroRecibo() + 1;
            cfg.setNumeroRecibo(nroRecibo);
            Double importe = Double.valueOf(importeTxt.getText().replace(",", "."));
            Double importe1 = Double.valueOf(importe1Txt.getText().replace(",", "."));
            Double importe2 = Double.valueOf(importe2Txt.getText().replace(",", "."));
            Double importe3 = Double.valueOf(importe3Txt.getText().replace(",", "."));
            Double saldoCliente = Double.valueOf(saldoFinalTxt.getText().replace(",", "."));
            saldoCliente = UtilCuentas.getRedondearDouble(saldoCliente);
            cliente.setSaldo(saldoCliente);
            Double total = importe
                    + importe1
                    + importe2
                    + importe3;
            rc.setCliente(cliente);
            rc.setFecha(new Date());
            rc.setImporte(importe);
            rc.setImporte1(importe1);
            rc.setImporte2(importe2);
            rc.setImporte3(importe3);
            rc.setNumero(nroRecibo);
            rc.setTipoDePago(tipoDePago);
            if (importe1 > 0.0) {
                rc.setTipoDePago1(tipoDePago1);
            }
            if (importe2 > 0.0) {
                rc.setTipoDePago2(tipoDePago2);
            }
            if (importe3 > 0.0) {
                rc.setTipoDePago3(tipoDePago3);
            }
            ccc.setCliente(cliente);
            ccc.setRecibo(rc);
            ccc.setDebe(0.00);
            ccc.setHaber(total);
            ccc.setFecha(new Date());
            ccc.setSaldo(saldoCliente);
            ccc.setTipoComprobante("RC");
            try {
                Integer resultado = new CobranzaService().grabarReciboCompleto(rc, cliente, ccc, cfg);
            } catch (Exception ex) {
                Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "ERROR 218 - REGISTRANDO COBRANZA");
                return;
            }
            JOptionPane.showMessageDialog(this, "PAGO APLICADO");
            volver();
        }
    }//GEN-LAST:event_ingresarPagoBtnKeyPressed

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
            java.util.logging.Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new IngresarCobranzaFrame(null, null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelarBtn;
    private javax.swing.JComboBox<String> combo;
    private javax.swing.JComboBox<String> combo1;
    private javax.swing.JComboBox<String> combo2;
    private javax.swing.JComboBox<String> combo3;
    private javax.swing.JTextField importe1Txt;
    private javax.swing.JTextField importe2Txt;
    private javax.swing.JTextField importe3Txt;
    private javax.swing.JTextField importeTxt;
    private javax.swing.JButton ingresarPagoBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField nombreTxt;
    private javax.swing.JPanel panel;
    private javax.swing.JTextField saldoFinalTxt;
    private javax.swing.JTextField saldoTxt;
    // End of variables declaration//GEN-END:variables

    private void llenarFrame() {
        this.setLocationRelativeTo(null);
        importeTxt.setText("0.00");
        nombreTxt.setText(cliente.getRazonSocial());
        saldoTxt.setText(df.format(cliente.getSaldo()));
        combo.removeAllItems();
        combo.addItem("");
        combo.setVisible(false);
        combo1.removeAllItems();
        combo1.addItem("");
        combo1.setVisible(false);
        combo2.removeAllItems();
        combo2.addItem("");
        combo2.setVisible(false);
        combo3.removeAllItems();
        combo3.addItem("");
        combo3.setVisible(false);
        tipos = null;
        try {
            tipos = new TipoDePagoService().getAllTiposDePago();
        } catch (Exception ex) {
            Logger.getLogger(IngresarCobranzaFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 214 - TIPOS DE PAGO");
            return;
        }
        for (TipoDePago t : tipos) {
            combo.addItem(t.getDetalle());
            combo1.addItem(t.getDetalle());
            combo2.addItem(t.getDetalle());
            combo3.addItem(t.getDetalle());
        }
        combo.setSelectedIndex(1);
        combo1.setSelectedIndex(3);
        combo2.setSelectedIndex(4);
        combo3.setSelectedIndex(5);
        importe1Txt.setText("0.00");
        importe2Txt.setText("0.00");
        importe3Txt.setText("0.00");
        calcular(1);
        importeTxt.requestFocus();
        importeTxt.selectAll();
    }

    private void volver() {
        if (opc == 1) {
            CuentaCorrienteClientesFrame cccf = new CuentaCorrienteClientesFrame();
            cccf.setVisible(true);
            this.dispose();
        }
        if (opc == 2) {
            FacturaVentaFrame cccf = new FacturaVentaFrame();
            cccf.setVisible(true);
            this.dispose();
        }
        if (opc == 3) {
            ListadoDeudoresFrame cccf = new ListadoDeudoresFrame();
            cccf.setVisible(true);
            this.dispose();
        }
        System.out.println(opc);
    }

    private void calcular(int inicio) {
        int row = combo.getSelectedIndex() - 1;
        int row1 = combo1.getSelectedIndex() - 1;
        int row2 = combo2.getSelectedIndex() - 1;
        int row3 = combo3.getSelectedIndex() - 1;
        Double saldoAnterior = cliente.getSaldo();
        Double importe = 0.0;
        Double importe1 = 0.0;
        Double importe2 = 0.0;
        Double importe3 = 0.0;
        Double totalPago = 0.0;
        Double vuelto = 0.0;
        if (inicio != 1) {
            if (importeTxt.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "ESTE CAMPO NO DEBE ESTAR VACIO");
                importeTxt.requestFocus();
                importeTxt.selectAll();
            }
        }
        if (importe1Txt.getText().isEmpty()) {
            if (importe2Txt.getText().isEmpty()) {
                if (importe3Txt.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "DEBE INGRESAR MINIMO UN IMPORTE");
                    importeTxt.requestFocus();
                    importeTxt.selectAll();
                    return;
                }
            }
        }

        if (!importeTxt.getText().isEmpty()) {
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "SELECCIONE TIPO DE PAGO");
                combo.requestFocus();
                combo.addFocusListener(null);
                combo.showPopup();
                return;
            }
            importe = Double.valueOf(importeTxt.getText().replaceAll(",", "."));
        }

        if (!importe1Txt.getText().isEmpty()) {
            if (row1 < 0) {
                JOptionPane.showMessageDialog(this, "SELECCIONE TIPO DE PAGO");
                combo1.requestFocus();
                combo1.addFocusListener(null);
                combo1.showPopup();
                return;
            }
            importe1 = Double.valueOf(importe1Txt.getText().replaceAll(",", "."));
        }

        if (!importe2Txt.getText().isEmpty()) {
            if (row2 < 0) {
                JOptionPane.showMessageDialog(this, "SELECCIONE TIPO DE PAGO");
                combo2.requestFocus();
                combo2.addFocusListener(null);
                combo2.showPopup();
                return;
            }
            importe2 = Double.valueOf(importe2Txt.getText().replaceAll(",", "."));
        }

        if (!importe3Txt.getText().isEmpty()) {
            if (row3 < 0) {
                JOptionPane.showMessageDialog(this, "SELECCIONE TIPO DE PAGO");
                combo3.requestFocus();
                combo3.addFocusListener(null);
                combo3.showPopup();
                return;
            }
            importe3 = Double.valueOf(importe3Txt.getText().replaceAll(",", "."));
        }

        totalPago += importe + importe1 + importe2 + importe3;
        vuelto += saldoAnterior - totalPago;
        saldoFinalTxt.setText(df.format(vuelto));
        ingresarPagoBtn.requestFocus();
    }
}
