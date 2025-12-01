package org.uv.tcswpractica03.view;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.uv.tcswpractica03.DAODepartamento;
import org.uv.tcswpractica03.DAOEmpleado;
import org.uv.tcswpractica03.Departamento;
import org.uv.tcswpractica03.Empleados;

public class ListaDepartamentos extends javax.swing.JFrame {

    public ListaDepartamentos() {
        initComponents();
        cargarDepartamentos();
        cargarEmpleados();

    }

    public void reload() {
        cargarDepartamentos();
        cargarEmpleados();

    }

    private void cargarDepartamentos() {
        DAODepartamento dao = new DAODepartamento();
        List<Departamento> lista = dao.findAll();

        DefaultTableModel model = (DefaultTableModel) jtDepartamentos.getModel();
        model.setRowCount(0);

        for (Departamento d : lista) {
            Object[] fila = {d.getClave(), d.getNombre()};
            model.addRow(fila);
        }
    }

    private Long seleccionarDepartamento() {
        int fila = jtDepartamentos.getSelectedRow();
        if (fila >= 0) {
            return (Long) jtDepartamentos.getValueAt(fila, 0);
        } else {
            JOptionPane.showMessageDialog(this, "No seleccionaste ningún departamento");
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtDepartamentos = new javax.swing.JTable();
        btnEliminarDepartamento = new javax.swing.JButton();
        btnCrearDepartamento = new javax.swing.JButton();
        btnModificarDepartamento = new javax.swing.JButton();
        btnEliminarEmpleado = new javax.swing.JButton();
        btnCrearEmpleado = new javax.swing.JButton();
        btnModificarEmpleado = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtEmpleados = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("DEPARTAMENTOS");

        jtDepartamentos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Clave", "Nombre"
            }
        ));
        jScrollPane1.setViewportView(jtDepartamentos);
        if (jtDepartamentos.getColumnModel().getColumnCount() > 0) {
            jtDepartamentos.getColumnModel().getColumn(1).setResizable(false);
        }

        btnEliminarDepartamento.setText("Eliminar");
        btnEliminarDepartamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarDepartamentoActionPerformed(evt);
            }
        });

        btnCrearDepartamento.setText("Nuevo");
        btnCrearDepartamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearDepartamentoActionPerformed(evt);
            }
        });

        btnModificarDepartamento.setText("Modificar");
        btnModificarDepartamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarDepartamentoActionPerformed(evt);
            }
        });

        btnEliminarEmpleado.setText("Eliminar");
        btnEliminarEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEmpleadoActionPerformed(evt);
            }
        });

        btnCrearEmpleado.setText("Nuevo");
        btnCrearEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearEmpleadoActionPerformed(evt);
            }
        });

        btnModificarEmpleado.setText("Modificar");
        btnModificarEmpleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarEmpleadoActionPerformed(evt);
            }
        });

        jButton1.setText("Asignar Dpto");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setText("EMPLEADOS");

        jtEmpleados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Clave", "Nombre", "Telefono", "Direccion", "Departamento"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Long.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jtEmpleados);

        jButton2.setText("jButton2");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 465, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 263, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(141, 141, 141)
                                .addComponent(btnCrearEmpleado)
                                .addGap(18, 18, 18)
                                .addComponent(btnModificarEmpleado)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEliminarEmpleado)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton1))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
                            .addComponent(jScrollPane1))
                        .addGap(42, 42, 42)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(128, 128, 128)
                        .addComponent(btnCrearDepartamento)
                        .addGap(18, 18, 18)
                        .addComponent(btnModificarDepartamento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminarDepartamento)))
                .addContainerGap(74, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton2)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminarDepartamento)
                    .addComponent(btnCrearDepartamento)
                    .addComponent(btnModificarDepartamento))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEliminarEmpleado)
                            .addComponent(btnCrearEmpleado)
                            .addComponent(btnModificarEmpleado)
                            .addComponent(jButton1)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 467, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarDepartamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarDepartamentoActionPerformed
        Long id = seleccionarDepartamento();
        if (id != null) {
            DAODepartamento dao = new DAODepartamento();
            Departamento eliminado = dao.eliminar(id);
            if (eliminado != null) {
                JOptionPane.showMessageDialog(this, "Departamento eliminado corrcetamente");
                cargarDepartamentos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar departamento");
            }
        }
    }//GEN-LAST:event_btnEliminarDepartamentoActionPerformed

    private void btnCrearDepartamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearDepartamentoActionPerformed
        String nombre = JOptionPane.showInputDialog("Ingrese nombre del departamento:");
        if (nombre != null && !nombre.trim().isEmpty()) {
            DAODepartamento dao = new DAODepartamento();
            Departamento d = new Departamento();
            d.setNombre(nombre);
            boolean valid = dao.guardar(d);
            if (valid) {
                JOptionPane.showMessageDialog(this, "Departamento creado correctamente");
                cargarDepartamentos();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Ingresa un nombre correcto");
        }

    }//GEN-LAST:event_btnCrearDepartamentoActionPerformed

    private void btnModificarDepartamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarDepartamentoActionPerformed
        Long id = seleccionarDepartamento();
        if (id != null) {
            String nuevoNombre = JOptionPane.showInputDialog("Ingrese nuevo nombre del departamento:");
            if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
                DAODepartamento dao = new DAODepartamento();
                Departamento d = new Departamento();
                d.setNombre(nuevoNombre);
                Departamento modificado = dao.modificar(d, id);
                if (modificado != null) {
                    JOptionPane.showMessageDialog(this, "Departamento modificado correctamente");
                    cargarDepartamentos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al modificar departamento");
                }
            }
        }
    }//GEN-LAST:event_btnModificarDepartamentoActionPerformed

    private void btnEliminarEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEmpleadoActionPerformed
        Long id = seleccionarEmpleado();
        if (id != null) {
            DAOEmpleado dao = new DAOEmpleado();
            Empleados eliminado = dao.eliminar(id);
            if (eliminado != null) {
                JOptionPane.showMessageDialog(this, "Empleado eliminado corrcetamente");
                cargarEmpleados();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar Empleado");
            }
        }
    }//GEN-LAST:event_btnEliminarEmpleadoActionPerformed

    private void btnCrearEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearEmpleadoActionPerformed
        try {
            EmpleadosGUI empleado = new EmpleadosGUI();
            jPanel2.add(empleado);
            empleado.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al crear empleado");
        } finally {
            cargarEmpleados();
        }
    }//GEN-LAST:event_btnCrearEmpleadoActionPerformed

    private void cargarEmpleados() {
        DAOEmpleado dao = new DAOEmpleado();
        List<Empleados> lista = dao.findAll();

        DefaultTableModel model = (DefaultTableModel) jtEmpleados.getModel();
        model.setRowCount(0);
        for (Empleados d : lista) {
            String nombreDpto;

            if (d.getDepartamento() == null || d.getDepartamento().getNombre() == null || d.getDepartamento().getNombre().trim().isEmpty()) {
                nombreDpto = "Sin Asociar";
            } else {
                nombreDpto = d.getDepartamento().getNombre();
            }

            Object[] fila = {d.getClave(), d.getNombre(), d.getTelefono(), d.getDireccion(), nombreDpto};
            model.addRow(fila);
        }
    }

    private Long seleccionarEmpleado() {
        int fila = jtEmpleados.getSelectedRow();
        if (fila >= 0) {
            return (Long) jtEmpleados.getValueAt(fila, 0);
        } else {
            JOptionPane.showMessageDialog(this, "No seleccionaste ningun Empleados");
            return null;
        }
    }

    private void btnModificarEmpleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarEmpleadoActionPerformed
        Long id = seleccionarEmpleado();
        if (id != null) {
            String nuevoNombre = JOptionPane.showInputDialog("Ingrese nuevo nombre del Empleados:");
            if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
                DAOEmpleado dao = new DAOEmpleado();
                Empleados d = new Empleados();
                d.setNombre(nuevoNombre);
                Empleados modificado = dao.modificar(d, id);
                if (modificado != null) {
                    JOptionPane.showMessageDialog(this, "Empleados modificado correctamente");
                    cargarEmpleados();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al modificar Empleados");
                }
            }
        }
    }//GEN-LAST:event_btnModificarEmpleadoActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Long idEmpleado = seleccionarEmpleado();
        Long idDepartamento = seleccionarDepartamento();

        if (idEmpleado != null && idDepartamento != null) {
            DAODepartamento daoD = new DAODepartamento();
            Departamento dpto = daoD.findByID(idDepartamento);

            DAOEmpleado daoE = new DAOEmpleado();
            Empleados empleado = daoE.findByID(idEmpleado);

            if (dpto != null && empleado != null) {
                daoD.addEmpleado(dpto, empleado);
                JOptionPane.showMessageDialog(this, "Empleado asociado correctamento.");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el departamento o el empleado.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Debes seleccionar un empleado y un departamento.");
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        reload();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(ListaDepartamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ListaDepartamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ListaDepartamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ListaDepartamentos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ListaDepartamentos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCrearDepartamento;
    private javax.swing.JButton btnCrearEmpleado;
    private javax.swing.JButton btnEliminarDepartamento;
    private javax.swing.JButton btnEliminarEmpleado;
    private javax.swing.JButton btnModificarDepartamento;
    private javax.swing.JButton btnModificarEmpleado;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jtDepartamentos;
    private javax.swing.JTable jtEmpleados;
    // End of variables declaration//GEN-END:variables
}
