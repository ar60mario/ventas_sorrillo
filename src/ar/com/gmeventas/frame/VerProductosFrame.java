package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.Rubro;
import ar.com.gmeventas.entities.SubRubro;
import ar.com.gmeventas.main.Main2Frame;
import ar.com.gmeventas.services.ProductoService;
import ar.com.gmeventas.services.RubroService;
import ar.com.gmeventas.services.SubRubroService;
import ar.com.gmeventas.util.UtilFrame;
import java.awt.Rectangle;
import java.text.DecimalFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VerProductosFrame extends javax.swing.JFrame {

    private List<Producto> productos;
    private final DecimalFormat df = new DecimalFormat("#0.00");
    private Integer row;
    private Integer row2;
    private String filtro;
    private List<Rubro> rubros;
    private List<SubRubro> subRubros;

    public VerProductosFrame(String filtro, Integer row2, List<Producto> productos) {
        initComponents();
        this.row2 = row2;
        this.productos = productos;
        this.filtro = filtro;
        limpiarCampos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        filtroTxt = new javax.swing.JTextField();
        buscarBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        modificarBtn = new javax.swing.JButton();
        volverBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        comboR = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        comboS = new javax.swing.JComboBox<>();
        aplicarBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("PRODUCTO:");

        filtroTxt.setText("FILTRO");

        buscarBtn.setText("BUSCAR");
        buscarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarBtnActionPerformed(evt);
            }
        });

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CODIGO", "DETALLE", "PREC.FC", "IMP.FC", "PREC.AUT.", "IMP.AUT.", "RUBRO", "SUB-R"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabla);

        modificarBtn.setText("MODIFICAR");
        modificarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modificarBtnActionPerformed(evt);
            }
        });

        volverBtn.setText("VOLVER");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        jLabel2.setText("Rubro:");

        comboR.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setText("Sub Rubro:");

        comboS.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        aplicarBtn.setText("Aplicar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 917, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(filtroTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(buscarBtn)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(modificarBtn)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboR, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboS, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(aplicarBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(volverBtn)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(filtroTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscarBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(modificarBtn)
                    .addComponent(volverBtn)
                    .addComponent(jLabel2)
                    .addComponent(comboR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(comboS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(aplicarBtn))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buscarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarBtnActionPerformed
        buscar();
    }//GEN-LAST:event_buscarBtnActionPerformed

    private void modificarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarBtnActionPerformed
        modificar();
    }//GEN-LAST:event_modificarBtnActionPerformed

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();
    }//GEN-LAST:event_volverBtnActionPerformed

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
            java.util.logging.Logger.getLogger(VerProductosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VerProductosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VerProductosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VerProductosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VerProductosFrame(null, null, null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton aplicarBtn;
    private javax.swing.JButton buscarBtn;
    private javax.swing.JComboBox<String> comboR;
    private javax.swing.JComboBox<String> comboS;
    private javax.swing.JTextField filtroTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton modificarBtn;
    private javax.swing.JTable tabla;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void limpiarCampos() {
        System.out.println(row);
        System.out.println(filtro);
        System.out.println(productos);
//        JOptionPane.showMessageDialog(this, "VER");
        
        rubros = null;
        subRubros = null;
        try {
            rubros = new RubroService().getAllRubros();
            subRubros = new SubRubroService().getAllSubRubros();
        } catch (Exception ex) {
            Logger.getLogger(VerProductosFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR Nro 243 - RUBRO SUBRUBRO");
            return;
        }
        comboR.removeAllItems();
        comboS.removeAllItems();
        comboR.addItem("");
        comboS.addItem("");
        if (row != null) {
            filtroTxt.setText("");
            buscar();
        } else {
            filtroTxt.setText(filtro);
            buscar2();
        }
        
    }

    private void buscar() {
        filtro = filtroTxt.getText();
        productos = null;
        if (!filtro.isEmpty()) {
            try {
                productos = new ProductoService().getProductosByFiltro(filtro);
            } catch (Exception ex) {
                Logger.getLogger(VerProductosFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            try {
                productos = new ProductoService().getProductosActivos();
            } catch (Exception ex) {
                Logger.getLogger(VerProductosFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        UtilFrame.limpiarTabla(tabla);
        if (productos != null && !productos.isEmpty()) {
            DefaultTableModel tbl = (DefaultTableModel) tabla.getModel();
            for (Producto p : productos) {
                Object o[] = new Object[8];
                o[0] = p.getCodigo();
                o[1] = p.getDetalle();
                o[2] = df.format(p.getPrecio());
                o[3] = df.format(p.getImpuesto());
                o[4] = df.format(p.getPrecio2());
                o[5] = df.format(p.getImpuesto2());
                o[6] = p.getRubro().getNombre();
                o[7] = p.getSubRubro().getDetalle();
                tbl.addRow(o);
            }
            if (row != null) {
                Rectangle rect = tabla.getCellRect(row2, 0, true);
                tabla.scrollRectToVisible(rect);
                tabla.clearSelection();
                tabla.setRowSelectionInterval(row2, row2);
                tabla.setModel(tbl);
            }
        }
    }
    
    private void buscar2() {
//        filtro = filtroTxt.getText();
//        productos = null;
//        if (!filtro.isEmpty()) {
//            try {
//                productos = new ProductoService().getProductosByFiltro(filtro);
//            } catch (Exception ex) {
//                Logger.getLogger(VerProductosFrame.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        } else {
//            try {
//                productos = new ProductoService().getProductosActivos();
//            } catch (Exception ex) {
//                Logger.getLogger(VerProductosFrame.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
        UtilFrame.limpiarTabla(tabla);
        if (productos != null && !productos.isEmpty()) {
            DefaultTableModel tbl = (DefaultTableModel) tabla.getModel();
            for (Producto p : productos) {
                Object o[] = new Object[8];
                o[0] = p.getCodigo();
                o[1] = p.getDetalle();
                o[2] = df.format(p.getPrecio());
                o[3] = df.format(p.getImpuesto());
                o[4] = df.format(p.getPrecio2());
                o[5] = df.format(p.getImpuesto2());
                o[6] = p.getRubro().getNombre();
                o[7] = p.getSubRubro().getDetalle();
                tbl.addRow(o);
            }
//            if (row != null) {
                Rectangle rect = tabla.getCellRect(row2, 0, true);
                tabla.scrollRectToVisible(rect);
                tabla.clearSelection();
                tabla.setRowSelectionInterval(row2, row2);
                tabla.setModel(tbl);
//            }
        }
    }

    private void volver() {
        Main2Frame mf = new Main2Frame();
        mf.setVisible(true);
        this.dispose();
    }

    private void modificar() {
        row = tabla.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "SELECCIONE UN PRODUCTO");
            return;
        }
        Producto p = productos.get(row);
        filtro = filtroTxt.getText();
        row2 = row;
        ModificarProducto2Frame mp2f = new ModificarProducto2Frame(filtro, row2, productos, p);
        mp2f.setVisible(true);
        this.dispose();
//        99
    }
}
