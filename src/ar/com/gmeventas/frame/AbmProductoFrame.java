package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.main.MainFrame;
import ar.com.gmeventas.services.ProductoService;
import ar.com.gmeventas.util.LectorDeExcel;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import jxl.Workbook;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

public class AbmProductoFrame extends javax.swing.JFrame {

    private List<Producto> listadoProducto = null;
    private DecimalFormat df = new DecimalFormat("#0.00");
    private final Logger logger = Logger.getLogger(this.getClass().getName());
    private DefaultTableModel tbl = null;
    private String filtro = "";

    public AbmProductoFrame(String filtro) {
        //getContentPane().setBackground(new java.awt.Color(0, 139, 139));
        initComponents();
        this.setLocationRelativeTo(null);
        this.filtro = filtro;
        limpiarCampos();
        llenarTabla();
        //stockBtn.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        volverBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaProductos = new javax.swing.JTable();
        modificarBtn = new javax.swing.JButton();
        nuevoBtn = new javax.swing.JButton();
        borrarBtn = new javax.swing.JButton();
        productoTxt = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        productoBtn = new javax.swing.JButton();
        importarBtn = new javax.swing.JButton();
        stockBtn = new javax.swing.JButton();
        excelBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("ABM PRODUCTOS");

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        tablaProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Detalle", "Precio", "Impuesto", "Rubro", "Sub rubro", "Sugerido", "Activo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Object.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, false, true, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tablaProductos);
        if (tablaProductos.getColumnModel().getColumnCount() > 0) {
            tablaProductos.getColumnModel().getColumn(0).setPreferredWidth(100);
            tablaProductos.getColumnModel().getColumn(1).setPreferredWidth(200);
            tablaProductos.getColumnModel().getColumn(2).setPreferredWidth(75);
            tablaProductos.getColumnModel().getColumn(3).setPreferredWidth(75);
            tablaProductos.getColumnModel().getColumn(4).setPreferredWidth(50);
            tablaProductos.getColumnModel().getColumn(5).setPreferredWidth(50);
            tablaProductos.getColumnModel().getColumn(6).setPreferredWidth(50);
            tablaProductos.getColumnModel().getColumn(7).setPreferredWidth(50);
        }

        modificarBtn.setText("Modificar");
        modificarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modificarBtnActionPerformed(evt);
            }
        });

        nuevoBtn.setText("Nuevo");
        nuevoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nuevoBtnActionPerformed(evt);
            }
        });

        borrarBtn.setText("Borrar");
        borrarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                borrarBtnActionPerformed(evt);
            }
        });

        productoTxt.setText("PRODUCTO");
        productoTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                productoTxtKeyPressed(evt);
            }
        });

        jLabel1.setText("Producto:");

        productoBtn.setText("Buscar");
        productoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productoBtnActionPerformed(evt);
            }
        });

        importarBtn.setText("Importar");
        importarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                importarBtnActionPerformed(evt);
            }
        });

        stockBtn.setText("Stock");
        stockBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockBtnActionPerformed(evt);
            }
        });

        excelBtn.setText("Excel");
        excelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                excelBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 986, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(nuevoBtn)
                        .addGap(18, 18, 18)
                        .addComponent(modificarBtn)
                        .addGap(18, 18, 18)
                        .addComponent(importarBtn)
                        .addGap(18, 18, 18)
                        .addComponent(stockBtn)
                        .addGap(18, 18, 18)
                        .addComponent(excelBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(borrarBtn)
                        .addGap(90, 90, 90)
                        .addComponent(volverBtn)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(productoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(productoBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(productoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(productoBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(volverBtn)
                    .addComponent(modificarBtn)
                    .addComponent(nuevoBtn)
                    .addComponent(borrarBtn)
                    .addComponent(importarBtn)
                    .addComponent(stockBtn)
                    .addComponent(excelBtn))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();

    }//GEN-LAST:event_volverBtnActionPerformed

    private void modificarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarBtnActionPerformed
        Producto producto = this.productoSeleccionado();
        filtro = productoTxt.getText();
        if (producto != null) {
            ModificarProductoFrame mcf = new ModificarProductoFrame(producto, this.filtro);
            mcf.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Por favor seleccione un producto para cntinuar");
        }
    }//GEN-LAST:event_modificarBtnActionPerformed

    private void nuevoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nuevoBtnActionPerformed
        NuevoProductoFrame nuevoProductoFrame = new NuevoProductoFrame();
        nuevoProductoFrame.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_nuevoBtnActionPerformed

    private void borrarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrarBtnActionPerformed
        borrarProducto();
    }//GEN-LAST:event_borrarBtnActionPerformed

    private void productoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productoBtnActionPerformed
        borrarTabla();
        this.llenarTabla();
    }//GEN-LAST:event_productoBtnActionPerformed

    private void productoTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_productoTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            borrarTabla();
            this.llenarTabla();
        } else {
            if (evt.getKeyCode() == KeyEvent.VK_ESCAPE) {
                MainFrame mf = new MainFrame();
                mf.setVisible(true);
                this.dispose();
            }
        }
    }//GEN-LAST:event_productoTxtKeyPressed

    private void importarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_importarBtnActionPerformed
        importar();
    }//GEN-LAST:event_importarBtnActionPerformed

    private void stockBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockBtnActionPerformed
        int row = tablaProductos.getSelectedRow();
        if (row > -1) {
            Producto p = listadoProducto.get(row);
            stock(p);
        }
    }//GEN-LAST:event_stockBtnActionPerformed

    private void excelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excelBtnActionPerformed
        excel();

        /*
        
        
        try {
//            hoja1.addCell(new jxl.write.Label(0, 0, "JONI - Productos"));
//            hoja1.addCell(new jxl.write.Label(0, 1, "CODIGO"));
//            hoja1.addCell(new jxl.write.Label(1, 1, "DETALLE"));
//            hoja1.addCell(new jxl.write.Label(2, 1, "COSTO"));
//            hoja1.addCell(new jxl.write.Label(3, 1, "LISTA 1"));
//            hoja1.addCell(new jxl.write.Label(4, 1, "LISTA 2"));
//            hoja1.addCell(new jxl.write.Label(5, 1, "LISTA 3"));
//            hoja1.addCell(new jxl.write.Label(6, 1, "STOCK MINIMO"));
//            hoja1.addCell(new jxl.write.Label(7, 1, "STOCK"));
            DefaultTableModel tbl = (DefaultTableModel) tabla.getModel();
            int y = 0;
            int rows = tabla.getRowCount();
            for (Producto p : productos) {
                String cod = p.getCodigo().toString();
                String det = p.getDetalle();
                Double pre = p.getPrecio().getPrecioCosto();
//            for (int i = 0; i < rows; i++) {
                hoja1.addCell(new jxl.write.Label(0, y, cod));
                hoja1.addCell(new jxl.write.Label(1, y, det));
                hoja1.addCell(new jxl.write.Number(2, y, pre));
//                hoja1.addCell(new jxl.write.Label(3, y, tbl.getValueAt(i, 3).toString()));
//                hoja1.addCell(new jxl.write.Label(4, y, tbl.getValueAt(i, 4).toString()));
//                hoja1.addCell(new jxl.write.Label(5, y, tbl.getValueAt(i, 5).toString()));
//                hoja1.addCell(new jxl.write.Label(6, y, tbl.getValueAt(i, 6).toString()));
//                hoja1.addCell(new jxl.write.Label(7, y, tbl.getValueAt(i, 7).toString()));
//                hoja1.addCell(new jxl.write.Label(8, y, tbl.getValueAt(i, 8).toString()));
                y += 1;
            }
        
        
         */
    }//GEN-LAST:event_excelBtnActionPerformed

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
            java.util.logging.Logger.getLogger(AbmProductoFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AbmProductoFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AbmProductoFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AbmProductoFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AbmProductoFrame(null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton borrarBtn;
    private javax.swing.JButton excelBtn;
    private javax.swing.JButton importarBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton modificarBtn;
    private javax.swing.JButton nuevoBtn;
    private javax.swing.JButton productoBtn;
    private javax.swing.JTextField productoTxt;
    private javax.swing.JButton stockBtn;
    private javax.swing.JTable tablaProductos;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void llenarTabla() {
        this.filtro = productoTxt.getText();
        try {
            ProductoService productoService = new ProductoService();
            listadoProducto = productoService.getProductosByFiltro(filtro);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "error con la base de datos");
        }
        tbl = (DefaultTableModel) tablaProductos.getModel();
        if (listadoProducto != null && !listadoProducto.isEmpty()) {
            for (Producto producto : listadoProducto) { // Recorro la lista de productos y lleno la tabla.
                Object[] fila = new Object[8];
                fila[0] = producto.getCodigo();
//                fila[1] = producto.getCodigoBarras();
                fila[1] = producto.getDetalle();
                fila[2] = producto.getPrecio();
                fila[3] = producto.getImpuesto();
                fila[4] = producto.getRubro().getCodigo();
                fila[5] = producto.getSubRubro().getCodigo();
                fila[6] = producto.getSugerido();
                if (producto.getInactivo()) {
                    fila[7] = "Inactivo";
                } else {
                    fila[7] = "Activo";
                }
                tbl.addRow(fila); // Agrego la fila a la tabla
            }
        }
        tablaProductos.setModel(tbl); // Pongo la tabla visible.
    }

    private Producto productoSeleccionado() {
        Producto producto = null;
        int filaSeleccionada = tablaProductos.getSelectedRow();
        if (filaSeleccionada != -1 && listadoProducto != null && !listadoProducto.isEmpty()) {
            producto = listadoProducto.get(filaSeleccionada);
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un Producto de la lista");
        }
        return producto;
    }

    private void borrarProducto() {
        int filaSeleccionada = tablaProductos.getSelectedRow();
        if (filaSeleccionada != -1) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Desea eliminar el Producto?",
                    "Borrar",
                    JOptionPane.OK_CANCEL_OPTION);
            if (confirm == JOptionPane.OK_OPTION) {
                Producto prodABorrar = getProductoSeleccionado();
                try {
                    new ProductoService().deleteProducto(prodABorrar);
                    listadoProducto.remove(filaSeleccionada);
                    borrarTabla();
                    llenarTabla();
                } catch (Exception ex) {
                    logger.log(Level.SEVERE, ex.getMessage());
                    JOptionPane.showMessageDialog(this,
                            "Ha ocurrido un error eliminando el Producto.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un Producto para eliminarlo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private Producto getProductoSeleccionado() {
        int filaSeleccionada = tablaProductos.getSelectedRow();
        if (filaSeleccionada != -1) {
            Producto producto = listadoProducto.get(filaSeleccionada);
            return producto;
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un Producto de la lista.");
        }
        return null;
    }

    private void limpiarCampos() {
        productoTxt.setText(this.filtro);
    }

    private void borrarTabla() {
        try {
            DefaultTableModel modelo = (DefaultTableModel) tablaProductos.getModel();
            int filas = tablaProductos.getRowCount();
            for (int i = 0; filas > i; i++) {
                modelo.removeRow(0);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al limpiar la tabla.");
        }
    }

    private void importar() {
        JFileChooser selector = new JFileChooser();
        selector.showOpenDialog(this);
        File archivo = selector.getSelectedFile();
        if (archivo != null) {
            if (LectorDeExcel.validarExtension(archivo)) {
                ImportarProductoFrame ipf = new ImportarProductoFrame(archivo);
                ipf.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "El formato elegido no está soportado.",
                        "Atencion",
                        JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void stock(Producto p) {
        ModificaStockFrame sf = new ModificaStockFrame(p, filtro);
        sf.setVisible(true);
        this.dispose();
    }

    private void volver() {
        MainFrame mainFrame = new MainFrame();
        mainFrame.setVisible(true);
        this.dispose();
    }

    private void excel() {
        String rutaArchivo = "c:/ventasDaniela/data/excel/productos.xls";
        File archivo = new File(rutaArchivo);
        if (archivo.exists()) {
            archivo.delete();
        }
        try {
            archivo.createNewFile();
        } catch (IOException ex) {
            return;
        }
        WritableWorkbook libro;
        try {
            libro = Workbook.createWorkbook(archivo);
        } catch (IOException ex) {
            return;
        }
        WritableSheet hoja1 = libro.createSheet("Productos", 0);
        try {
            hoja1.addCell(new jxl.write.Label(0, 0, "Dulcylandya - Productos"));
            hoja1.addCell(new jxl.write.Label(0, 1, "CODIGO"));
            hoja1.addCell(new jxl.write.Label(1, 1, "DETALLE"));
            hoja1.addCell(new jxl.write.Label(2, 1, "PRECIO"));
            int y = 2;
            for (Producto p : listadoProducto) {
                hoja1.addCell(new jxl.write.Label(0, y, p.getCodigo().toString()));
                hoja1.addCell(new jxl.write.Label(1, y, p.getDetalle()));
                hoja1.addCell(new jxl.write.Label(2, y, df.format(p.getPrecio() * 1.21)));
                y += 1;
            }
        } catch (WriteException ex) {
            JOptionPane.showMessageDialog(this, "Error configurando Excel");
        }
        try {
            libro.write();
            libro.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error: 987");
        } catch (WriteException ex) {
            JOptionPane.showMessageDialog(this, "Error: 988");
        }
        JOptionPane.showMessageDialog(this, "Excel creado correctamente");
        volver();
    }
}
