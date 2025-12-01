package org.uv.tcswpractica03;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DAODepartamento implements IDAOGeneral<Departamento, Long> {

    private static final Logger logger = Logger.getLogger(DAOEmpleado.class.getName());

    @Override
    public boolean guardar(Departamento pojo) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();

        try {
            session.save(pojo);
            t.commit();
            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al guardar departamento: {0}", e.getMessage());
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Departamento eliminar(Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();

        try {
            Departamento dpto = session.get(Departamento.class, id);
            if (dpto != null) {
                session.delete(dpto);
                t.commit();
                return dpto;
            }
            return null;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al eliminar departamento: {0}", e.getMessage());
            return null;
        } finally {
            session.close();
        }
    }

    @Override
    public Departamento modificar(Departamento pojo, Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        try {
            Departamento dpto = session.get(Departamento.class, id);

            if (dpto != null) {
                Departamento nuevo = (Departamento) pojo;
                dpto.setClave(id);
                dpto.setNombre(nuevo.getNombre());

                session.update(dpto);
                t.commit();
                return dpto;
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al modificar departamento: {0}", e.getMessage());
            return null;
        } finally {
            session.close();
        }
        return null;
    }

    @Override
    public Departamento findByID(Long id) {
        Session session = HibernateUtils.getSession();
        Departamento dpto = null;
        try {
            dpto = session.get(Departamento.class, id);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al buscar empleado: {0}", e.getMessage());
            return null;
        } finally {
            session.close();
        }
        return dpto;
    }

    @Override
    public List<Departamento> findAll() {
        try (Session session = HibernateUtils.getSession()) {
            return session.createQuery("FROM Departamento", Departamento.class).list();
        }
    }

    public boolean addEmpleado(Departamento d, Empleados e) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();

        try {
            Departamento dpto = session.get(Departamento.class, d.getClave());
            if (dpto == null) {
                return false;
            }

            e.setDepartamento(dpto);
            dpto.getEmpleados().add(e);

            session.update(e);

            t.commit();
            return true;
        } catch (Exception ex) {
            logger.log(Level.SEVERE, "Error al agregar empleado: {0}", ex.getMessage());
            if (t != null) {
                t.rollback();
            }
            return false;
        } finally {
            session.close();
        }
    }

    public Empleados findEmpleado(Long clave) {
        try (Session session = HibernateUtils.getSession()) {
            return session.createQuery(
                    "FROM Empleados e WHERE e.clave = :clave", Empleados.class)
                    .setParameter("clave", clave)// < ^
                    .uniqueResult();
        }
    }
}
