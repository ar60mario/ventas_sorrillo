package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.Rubro;
import ar.com.gmeventas.entities.SubRubro;
import ar.com.gmeventas.main.Main2Frame;
import ar.com.gmeventas.services.ConfiguracionService;
import ar.com.gmeventas.services.ProductoService;
import ar.com.gmeventas.services.RubroService;
import ar.com.gmeventas.services.SubRubroService;
import ar.com.gmeventas.util.Constantes;
import ar.com.gmeventas.util.UtilCuentas;
import ar.com.gmeventas.util.UtilFrame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import jxl.Workbook;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

public class ListaPreciosFrame extends javax.swing.JFrame {

    private JPanel contentPanel;
    private List<Rubro> rubros;
    private List<SubRubro> subRubros;
    private List<Producto> productos;
    private Float porcentualIva;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    public ListaPreciosFrame() {
        initComponents();
        limpiarCampos();
        cargarRubrosAndSub();
        cargarCombos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        volverBtn = new javax.swing.JButton();
        ponerEnListaBtn = new javax.swing.JButton();
        sacarDeListaBtn = new javax.swing.JButton();
        comboR = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        comboS = new javax.swing.JComboBox<>();
        cambiarBtn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        combo = new javax.swing.JComboBox<>();
        activoBtn = new javax.swing.JButton();
        inactivoBtn = new javax.swing.JButton();
        excelBtn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        combo2 = new javax.swing.JComboBox<>();
        filtrarBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CONFIGURAR LISTA DE PRECIOS");

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Código", "Detalle", "Precio", "Rubro", "SubRubro", "En Lista", "ACTIVO"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabla);

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        ponerEnListaBtn.setText("Poner En Lista");
        ponerEnListaBtn.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                ponerEnListaBtnFocusLost(evt);
            }
        });
        ponerEnListaBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ponerEnListaBtnActionPerformed(evt);
            }
        });

        sacarDeListaBtn.setText("Sacar de Lista");
        sacarDeListaBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sacarDeListaBtnActionPerformed(evt);
            }
        });

        comboR.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel1.setText("Rubro:");

        jLabel2.setText("Sub Rubro:");

        comboS.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cambiarBtn.setText("Cambiar");
        cambiarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cambiarBtnActionPerformed(evt);
            }
        });

        jLabel3.setText("Rubro:");

        combo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        combo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboActionPerformed(evt);
            }
        });

        activoBtn.setText("Activo");
        activoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                activoBtnActionPerformed(evt);
            }
        });

        inactivoBtn.setText("Inactivo");
        inactivoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inactivoBtnActionPerformed(evt);
            }
        });

        excelBtn.setText("Excel");
        excelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                excelBtnActionPerformed(evt);
            }
        });

        jLabel4.setText("SubRubro:");

        combo2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        filtrarBtn.setText("Filtrar");
        filtrarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                filtrarBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(panelLayout.createSequentialGroup()
                        .addComponent(ponerEnListaBtn)
                        .addGap(18, 18, 18)
                        .addComponent(sacarDeListaBtn)
                        .addGap(18, 18, 18)
                        .addComponent(activoBtn)
                        .addGap(18, 18, 18)
                        .addComponent(inactivoBtn)
                        .addGap(18, 18, 18)
                        .addComponent(excelBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(volverBtn))
                    .addGroup(panelLayout.createSequentialGroup()
                        .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(comboR, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(comboS, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cambiarBtn))
                            .addGroup(panelLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(combo, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(combo2, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(filtrarBtn)))
                        .addGap(0, 146, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(combo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(combo2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(filtrarBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 382, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(comboR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(comboS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cambiarBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(volverBtn)
                    .addComponent(ponerEnListaBtn)
                    .addComponent(sacarDeListaBtn)
                    .addComponent(activoBtn)
                    .addComponent(inactivoBtn)
                    .addComponent(excelBtn))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();
    }//GEN-LAST:event_volverBtnActionPerformed

    private void cambiarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cambiarBtnActionPerformed
        int rowT = tabla.getSelectedRow();
        int rowR = comboR.getSelectedIndex();
        int rowS = comboS.getSelectedIndex();
        if (rowT >= 0) {
            if (rowR > 0) {
                if (rowS > 0) {
                    Producto p = productos.get(rowT);
                    Rubro r = rubros.get(rowR - 1);
                    SubRubro s = subRubros.get(rowS - 1);
                    p.setRubro(r);
                    p.setSubRubro(s);
                    try {
                        new ProductoService().updateProducto(p);
                    } catch (Exception ex) {
                        Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
                    }
//                    int row = combo.getSelectedIndex();
//                    cargarProductos(row - 1);
                    filtrar();
                }
            }
        }
    }//GEN-LAST:event_cambiarBtnActionPerformed

    private void ponerEnListaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ponerEnListaBtnActionPerformed
        ponerEnLista();
    }//GEN-LAST:event_ponerEnListaBtnActionPerformed

    private void sacarDeListaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sacarDeListaBtnActionPerformed
        sacarDeLista();
        
        
    }//GEN-LAST:event_sacarDeListaBtnActionPerformed

    private void comboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboActionPerformed
        combo2.requestFocus();
    }//GEN-LAST:event_comboActionPerformed

    private void activoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_activoBtnActionPerformed
        int rowCount = tabla.getSelectedRowCount();
        int a[] = tabla.getSelectedRows();
        if (rowCount < 1) {
            JOptionPane.showMessageDialog(this, "DEBE SELECCIONARLAS PARA PONERLAS EN LISTA");
            return;
        }
        for (int n = rowCount - 1; n > -1; n--) {
            Producto pr = productos.get(a[n]);
            pr.setInactivo(false);
            try {
                new ProductoService().updateProducto(pr);
            } catch (Exception ex) {
                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
//        int row = combo.getSelectedIndex();
//        cargarProductos(row - 1);
        filtrar();
        
        
//        int rowT = tabla.getSelectedRow();
//        if (rowT >= 0) {
//            Producto p = productos.get(rowT);
//            p.setInactivo(false);
//            try {
//                new ProductoService().updateProducto(p);
//            } catch (Exception ex) {
//                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
//            }
////            int row = combo.getSelectedIndex();
////            cargarProductos(row - 1);
//            filtrar();
//        }
    }//GEN-LAST:event_activoBtnActionPerformed

    private void inactivoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inactivoBtnActionPerformed
        inactivo();
        
//        int rowT = tabla.getSelectedRow();
//        if (rowT >= 0) {
//            Producto p = productos.get(rowT);
//            p.setInactivo(true);
//            try {
//                new ProductoService().updateProducto(p);
//            } catch (Exception ex) {
//                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
//            }
//            int row = combo.getSelectedIndex();
//            cargarProductos(row - 1);
//            llenarTabla();
//        }
    }//GEN-LAST:event_inactivoBtnActionPerformed

    private void excelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excelBtnActionPerformed
        excel();
    }//GEN-LAST:event_excelBtnActionPerformed

    private void filtrarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filtrarBtnActionPerformed
        filtrar();
    }//GEN-LAST:event_filtrarBtnActionPerformed

    private void ponerEnListaBtnFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_ponerEnListaBtnFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_ponerEnListaBtnFocusLost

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
            java.util.logging.Logger.getLogger(ListaPreciosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ListaPreciosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ListaPreciosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ListaPreciosFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ListaPreciosFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton activoBtn;
    private javax.swing.JButton cambiarBtn;
    private javax.swing.JComboBox<String> combo;
    private javax.swing.JComboBox<String> combo2;
    private javax.swing.JComboBox<String> comboR;
    private javax.swing.JComboBox<String> comboS;
    private javax.swing.JButton excelBtn;
    private javax.swing.JButton filtrarBtn;
    private javax.swing.JButton inactivoBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panel;
    private javax.swing.JButton ponerEnListaBtn;
    private javax.swing.JButton sacarDeListaBtn;
    private javax.swing.JTable tabla;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void limpiarCampos() {
        contentPanel = panel;
        contentPanel.setBackground(new java.awt.Color(Constantes.getR(), Constantes.getG(), Constantes.getB()));
        JFrame jFrame = ListaPreciosFrame.this;
        jFrame.setLocationRelativeTo(null);
        String str0 = "LISTA PRECIOS - SISTEMA VENTAS";
        contentPanel.setBorder(new EmptyBorder(5, 5, 100, 5));
        contentPanel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED),
                str0, TitledBorder.LEFT, TitledBorder.BELOW_BOTTOM));
        jFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setContentPane(contentPanel);
        setContentPane(contentPanel);
        jFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                volver();
            }
        });
        UtilFrame.limpiarTabla(tabla);
        Configuracion cfg = null;
        try {
            cfg = new ConfiguracionService().getFacturas(1L);
        } catch (Exception ex) {
            Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 324 - CONFIGURACION");
            return;
        }
        porcentualIva = cfg.getIva();
        activoBtn.setVisible(false);
    }

    private void volver() {
        Main2Frame mf = new Main2Frame();
        mf.setVisible(true);
        this.dispose();
    }

    private void cargarCombos() {
        combo.removeAllItems();
        combo.addItem("");
        comboR.removeAllItems();
        comboR.addItem("");
        if (rubros != null && !rubros.isEmpty()) {
            for (Rubro r : rubros) {
                combo.addItem(r.getNombre());
                comboR.addItem(r.getNombre());
            }
        }
        comboS.removeAllItems();
        comboS.addItem("");
        combo2.removeAllItems();
        combo2.addItem("");
        if (subRubros != null && !subRubros.isEmpty()) {
            for (SubRubro s : subRubros) {
                String item = s.getDetalle();
                comboS.addItem(item);
                combo2.addItem(item);
            }
        }
    }

    private void cargarRubrosAndSub() {
        rubros = null;
        try {
            rubros = new RubroService().getAllRubros();
        } catch (Exception ex) {
            Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        subRubros = null;
        try {
            subRubros = new SubRubroService().getAllSubRubros();
        } catch (Exception ex) {
            Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void llenarTabla() {
        UtilFrame.limpiarTabla(tabla);
        if (productos != null && !productos.isEmpty()) {
            DefaultTableModel tbl = (DefaultTableModel) tabla.getModel();
            productos.stream().map((p) -> {
                Rubro ru = p.getRubro();
                String nombreRubro = ru.getNombre();
                SubRubro subRu = p.getSubRubro();
                String detalleSubRub = subRu.getDetalle();
                Double precio = p.getPrecio();
                precio = precio * (1 + porcentualIva / 100);
                precio = precio + p.getImpuesto();
                precio = UtilCuentas.getRedondearDouble(precio);
                Object o[] = new Object[7];
                o[0] = p.getCodigo();
                o[1] = p.getDetalle();
                o[2] = precio;
                o[3] = nombreRubro;
                o[4] = detalleSubRub;
                String enLista;
                if (p.getEnLista() != null) {
                    if (p.getEnLista()) {
                        enLista = "EN LISTA";
                    } else {
                        enLista = "NO";
                    }
                } else {
                    enLista = "NO";
                }
                o[5] = enLista;
                if (p.getInactivo() != null) {
                    if (p.getInactivo()) {
                        o[6] = "--INACTIVO--";
                    } else {
                        o[6] = "ACTIVO";
                    }
                } else {
                    o[6] = "--INACTIVO--";
                }
                return o;
            }).forEachOrdered((o) -> {
                tbl.addRow(o);
            });
            tabla.setModel(tbl);
        }
    }

    private void cargarProductos(Integer row) {
        if (row > 0) {
            Rubro r = rubros.get(row - 1);
            productos = null;
            try {
                productos = new ProductoService().getProductosActivosByRubro(r);
            } catch (Exception ex) {
                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void excel() {
        int row = combo.getSelectedIndex();
        String fecha = sdf.format(new Date());
        Rubro ru = rubros.get(row - 1);
        String rutaArchivo = "c:/ventasDaniela/data/Excel/"
                + fecha + "_precios_"
                + ru.getNombre() + ".xls";
        File archivo = new File(rutaArchivo);
        if (archivo.exists()) {
            archivo.delete();
        }
        try {
            archivo.createNewFile();
        } catch (IOException ex) {
            System.out.println(rutaArchivo);
            JOptionPane.showMessageDialog(this, "ERROR549");
            return;
        }
        WritableWorkbook libro;
        try {
            libro = Workbook.createWorkbook(archivo);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "ERROR556");
            return;
        }
        WritableSheet hoja1 = libro.createSheet("Precios", 0);
        try {
            hoja1.addCell(new jxl.write.Label(0, 0, "Dulcylandya - Productos"));
            hoja1.addCell(new jxl.write.Label(0, 1, "DETALLE"));
            hoja1.addCell(new jxl.write.Label(1, 1, "PRECIO"));
            int y = 2;
            for (Producto p : productos) {
                if (p.getEnLista() != null) {
                    if (p.getEnLista()) {
                        Double precio = p.getPrecio();
                        precio = precio * (1 + porcentualIva / 100);
                        precio = precio + p.getImpuesto();
                        precio = UtilCuentas.getRedondearDouble(precio);
                        hoja1.addCell(new jxl.write.Label(0, y, p.getDetalle()));
                        hoja1.addCell(new jxl.write.Number(1, y, precio));
                        y += 1;
                    }
                }
            }
        } catch (WriteException ex) {
            JOptionPane.showMessageDialog(this, "Error configurando Excel");
            return;
        }
        try {
            libro.write();
            libro.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error: 578");
            return;
        } catch (WriteException ex) {
            JOptionPane.showMessageDialog(this, "Error: 590");
            return;
        }
        JOptionPane.showMessageDialog(this, "Excel creado correctamente");
        volver();
    }

    private void filtrar() {
        int rowR = combo.getSelectedIndex();
        int rowS = combo2.getSelectedIndex();
        if (rowS < 1) {
            cargarProductos(rowR);
        } else {
            cargarProductos2(rowR, rowS);
        }
        llenarTabla();
    }

    private void cargarProductos2(Integer rowR, Integer rowS) {
        if (rowR > 0) {
            Rubro r = rubros.get(rowR - 1);
            if (rowS > 0) {
                SubRubro s = subRubros.get(rowS - 1);
                productos = null;
                try {
                    productos = new ProductoService().getProductosActivosByRubroAndSubRubro(r, s);
                } catch (Exception ex) {
                    Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    private void ponerEnLista() {
        int rowCount = tabla.getSelectedRowCount();
        int a[] = tabla.getSelectedRows();
        if (rowCount < 1) {
            JOptionPane.showMessageDialog(this, "DEBE SELECCIONARLAS PARA PONERLAS EN LISTA");
            return;
        }
        for (int n = rowCount - 1; n > -1; n--) {
            Producto pr = productos.get(a[n]);
            pr.setEnLista(true);
            try {
                new ProductoService().updateProducto(pr);
            } catch (Exception ex) {
                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
//        int row = combo.getSelectedIndex();
//        cargarProductos(row - 1);
        filtrar();
    }

    private void sacarDeLista() {
        int rowCount = tabla.getSelectedRowCount();
        int a[] = tabla.getSelectedRows();
        if (rowCount < 1) {
            JOptionPane.showMessageDialog(this, "DEBE SELECCIONARLAS PARA PONERLAS EN LISTA");
            return;
        }
        for (int n = rowCount - 1; n > -1; n--) {
            Producto pr = productos.get(a[n]);
            pr.setEnLista(false);
            try {
                new ProductoService().updateProducto(pr);
            } catch (Exception ex) {
                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
//        int row = combo.getSelectedIndex();
//        cargarProductos(row - 1);
        filtrar();
        
//        int rowT = tabla.getSelectedRow();
//        if (rowT >= 0) {
//            Producto p = productos.get(rowT);
//            p.setEnLista(false);
//            try {
//                new ProductoService().updateProducto(p);
//            } catch (Exception ex) {
//                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
//            }
////            int row = combo.getSelectedIndex();
////            cargarProductos(row - 1);
//            filtrar();
//        }
    }

    private void inactivo() {
        int rowCount = tabla.getSelectedRowCount();
        int a[] = tabla.getSelectedRows();
        if (rowCount < 1) {
            JOptionPane.showMessageDialog(this, "DEBE SELECCIONARLOS PARA DESACTIVAR");
            return;
        }
        for (int n = rowCount - 1; n > -1; n--) {
            Producto pr = productos.get(a[n]);
            pr.setInactivo(true);
            try {
                new ProductoService().updateProducto(pr);
            } catch (Exception ex) {
                Logger.getLogger(ListaPreciosFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        filtrar();
    }
}
