package ar.com.gmeventas.frame;

import ar.com.gmeventas.bo.ClienteBO;
import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.main.MainFrame;
import ar.com.gmeventas.services.ClienteService;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class AbmClienteFrame extends javax.swing.JFrame {

    private List<Cliente> listadoCliente = null;
    private final ClienteBO bo = new ClienteBO();
    private int paginaActual = 0;

    
    public AbmClienteFrame() {
        initComponents();
        this.llenarTabla();
        this.setearTabla();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        volverBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();
        modificarBtn = new javax.swing.JButton();
        nuevoBtn = new javax.swing.JButton();
        borrarBtn = new javax.swing.JButton();

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("ABM CLIENTES");

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CODIGO", "RAZON SOCIAL", "CUIT", "CATEGORIA IVA", "LISTA"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tablaClientes);
        if (tablaClientes.getColumnModel().getColumnCount() > 0) {
            tablaClientes.getColumnModel().getColumn(0).setPreferredWidth(15);
            tablaClientes.getColumnModel().getColumn(1).setPreferredWidth(200);
            tablaClientes.getColumnModel().getColumn(2).setPreferredWidth(40);
            tablaClientes.getColumnModel().getColumn(3).setPreferredWidth(100);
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(nuevoBtn)
                        .addGap(18, 18, 18)
                        .addComponent(modificarBtn)
                        .addGap(17, 17, 17)
                        .addComponent(borrarBtn)
                        .addGap(18, 18, 18)
                        .addComponent(volverBtn)
                        .addGap(0, 624, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 449, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(modificarBtn)
                    .addComponent(nuevoBtn)
                    .addComponent(volverBtn)
                    .addComponent(borrarBtn))
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        MainFrame mainFrame = new MainFrame();
        mainFrame.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_volverBtnActionPerformed

    private void modificarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarBtnActionPerformed
        Cliente cliente = this.getClienteSeleccionado();
        if (cliente != null) {
            ModificarClienteFrame mcf = new ModificarClienteFrame(cliente);
            mcf.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un Cliente de la lista.", "Atencion",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_modificarBtnActionPerformed

    private void nuevoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nuevoBtnActionPerformed
        NuevoClienteFrame ncf = new NuevoClienteFrame();
        ncf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_nuevoBtnActionPerformed

    private void borrarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_borrarBtnActionPerformed
        this.eliminarClienteSeleccionado();
    }//GEN-LAST:event_borrarBtnActionPerformed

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
            java.util.logging.Logger.getLogger(AbmClienteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AbmClienteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AbmClienteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AbmClienteFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AbmClienteFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton borrarBtn;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton modificarBtn;
    private javax.swing.JButton nuevoBtn;
    private javax.swing.JTable tablaClientes;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void llenarTabla() {
        listadoCliente = new ArrayList();

        try {
            ClienteService clienteService = new ClienteService();
            listadoCliente = clienteService.getClienteOrdenado(); // Obtengo los Clientes de la DB.
        } catch (Exception ex) {
            // Logear error y mostrarlo
            JOptionPane.showInternalMessageDialog(null, "Error");
        }

    }

    public void setearTabla() {
//        tablaClientes.removeColumn(null);
        DefaultTableModel tbl = (DefaultTableModel) tablaClientes.getModel();
//        tabla.addColumn("CODIGO");
//        tabla.addColumn("RAZON SOCIAL"); // Creo un nuevo modelo con las columnas
//        tabla.addColumn("CUIT");
        if (listadoCliente != null && !listadoCliente.isEmpty()) {

            for (Cliente cliente : listadoCliente) { // Recorro la lista de administradores y lleno la tabla.
                Object[] fila = new Object[5];
                fila[0] = cliente.getCodigo();
                fila[1] = cliente.getRazonSocial();
                fila[2] = cliente.getCuit();
                String ci;
                int cate;
                if (cliente.getCategoriaDeIva() != null) {
                    cate = cliente.getCategoriaDeIva();
                    switch (cate) {
                        case 1:
                            ci = "Resp. Inscripto";
                            break;
                        case 2:
                            ci = "Monotributo";
                            break;
                        case 3:
                            ci = "Exento";
                            break;
                        case 4:
                            ci = "Consumidor Final";
                            break;
//                        case 5:
//                            ci="Cons.Final DNI";
//                            break;
                        default:
                            ci = "Consumidor Final";
                    }
                } else {
                    ci = "Consumidor Final";
                    cate = 4;
                }
                fila[3] = ci;
                fila[4] = "GENERAL";
                Integer lista = cliente.getLista();
                if (lista > 0 && lista < 8) {
                    switch (lista) {
                        case 1:
                            fila[4] = "Lista 1";
                            break;
                        case 2:
                            fila[4] = "Lista 2";
                            break;
                        case 3:
                            fila[4] = "Lista 3";
                            break;
                        case 4:
                            fila[4] = "Lista 4";
                            break;
                        case 5:
                            fila[4] = "Lista 5";
                            break;
                        case 6:
                            fila[4] = "Lista 6";
                            break;
                        case 7:
                            fila[4] = "Lista 7";
                    }
                }
                tbl.addRow(fila); // Agrego la fila a la tabla
            }

        }
        tablaClientes.setModel(tbl); // Pongo la tabla visible.
    }

    private Cliente clienteSeleccionado() {
        Cliente cliente = new Cliente();
        return cliente;
    }

    private void eliminarClienteSeleccionado() {
        int filaSeleccionada = tablaClientes.getSelectedRow();
        if (filaSeleccionada != -1) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "¿Desea eliminar al Cliente?",
                    "Borrar - Cliente",
                    JOptionPane.OK_CANCEL_OPTION);
            if (confirm == JOptionPane.OK_OPTION) {
                Cliente clienteABorrar = getClienteSeleccionado();
                try {
                    new ClienteService().deleteCliente(clienteABorrar);
                    listadoCliente.remove(filaSeleccionada);
                    llenarTabla();
                    setearTabla();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this,
                            "Ha ocurrido un error eliminando al Cliente",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un Cliente para eliminarlo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private Cliente getClienteSeleccionado() {
        Cliente cliente = null;
        int filaSeleccionada = tablaClientes.getSelectedRow();
        if (filaSeleccionada != -1 && listadoCliente != null && !listadoCliente.isEmpty()) {
            cliente = listadoCliente.get(filaSeleccionada);
        } else {
//            logger.log(Level.WARNING, "No se selecciono ningun item de la lista");
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente de la lista.", "Atencion",
                    JOptionPane.INFORMATION_MESSAGE);
        }
        return cliente;
    }
}
