package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import entidad.Empleado;
import util.MySqlDBConexion;

public class EmpleadoModel {

	public int registraEmpleado(Empleado empleado) {
		int salida = -1;
		Connection cn = null;
		PreparedStatement ps = null;
		try {
			// 1 Crear la conexion a la BD
			cn = MySqlDBConexion.getConexion();

			// 2 Crear el SQL de insercion (Estado por defecto 1 que significa activo)
			String sql = "INSERT INTO empleado (nombre, apellido, area ,correo,fechaIngreso, fechaNacimiento, estado) VALUES (?,?,?,?,?,?,1)";

			// 3 Crear el PreparedStatement
			ps = cn.prepareStatement(sql);
			ps.setString(1, empleado.getNombre());
			ps.setString(2, empleado.getApellido());
			ps.setString(3, empleado.getArea());
			ps.setString(4, empleado.getCorreo());
			ps.setDate(5, java.sql.Date.valueOf(empleado.getFechaNacimiento()));
			ps.setDate(6, java.sql.Date.valueOf(empleado.getFechaIngreso()));
			
			System.out.println("SQL: " + ps);

			// 4 Ejecutar el SQL
			salida = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (cn != null)
					cn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return salida;
	}

	public List<Empleado> filtraEmpleado(String nombre, String apellido, String area, LocalDate fechaNac,
			LocalDate fechaIng ,String correo) {

		List<Empleado> lista = new ArrayList<Empleado>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			con = MySqlDBConexion.getConexion();
			String sql = "" + "SELECT idEmpleado, nombre,apellido,area, fechaNacimiento,fechaIngreso,correo, estado FROM empleado " + "WHERE "
					+ "nombre LIKE ? AND " + "(? = '' OR apellido = ? ) AND " + "(? = '' OR area = ? ) AND "
					+ "(? = '9999-12-31' OR fechaNacimiento <= ?) AND "
					+ "(? = '9999-12-31' OR fechaIngreso >= ?) AND ";
			ps = con.prepareStatement(sql);
			ps.setString(1, "%" + nombre + "%");
			ps.setString(2, apellido);
			ps.setString(3, area);
			ps.setDate(4, java.sql.Date.valueOf(fechaNac));
			ps.setDate(4, java.sql.Date.valueOf(fechaNac));
			ps.setDate(5, java.sql.Date.valueOf(fechaIng));
			ps.setDate(5, java.sql.Date.valueOf(fechaIng));
			ps.setString(6, correo);			

			System.out.println("SQL: " + ps);

			rs = ps.executeQuery();

			while (rs.next()) {
				Empleado a = new Empleado();
				a.setIdEmpleado(rs.getInt("idEmpleado"));
				a.setNombre(rs.getString("nombre"));
				a.setApellido(rs.getString("apellido"));
				a.setArea(rs.getString("area"));
				a.setFechaNacimiento(rs.getDate("fechaNacimiento").toLocalDate());
				a.setFechaNacimientoStr(rs.getDate("fechaNacimiento").toString());
				a.setFechaIngreso(rs.getDate("fechaIngreso").toLocalDate());
				a.setFechaIngresoStr(rs.getDate("fechaIngreso").toString());
				a.setCorreo(rs.getString("correo"));
				a.setEstado(rs.getInt("estado"));
				lista.add(a);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return lista;
	}

	public int eliminaEmpleado(int idEmpleado) {
		int salida = -1;
		Connection cn = null;
		PreparedStatement ps = null;
		try {
			// 1 Crear la conexion a la BD
			cn = MySqlDBConexion.getConexion();

			// 2 Crear el SQL de insercion
			String sql = "delete from empleado where idEmpleado = ?";

			// 3 Crear el PreparedStatement
			ps = cn.prepareStatement(sql);
			ps.setInt(1, idEmpleado);

			System.out.println("SQL: " + ps);

			// 4 Ejecutar el SQL
			salida = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (cn != null)
					cn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return salida;
	}

	public int actualizaEmpleado(Empleado empleado) {
		int salida = -1;
		Connection cn = null;
		PreparedStatement ps = null;
		try {
			// 1 Crear la conexion a la BD
			cn = MySqlDBConexion.getConexion();

			// 2 Crear el SQL de insercion
			String sql = "UPDATE empleado set nombre=?, apellido=?, area=?, fechaNacimiento=?,fechaIngreso=?,correo=?, estado=? where idEmpleado=?";

			// 3 Crear el PreparedStatement
			ps = cn.prepareStatement(sql);
			ps.setString(1, empleado.getNombre());
			ps.setString(2, empleado.getApellido());
			ps.setString(3, empleado.getArea());
			ps.setDate(4, java.sql.Date.valueOf(empleado.getFechaNacimiento()));
			ps.setDate(5, java.sql.Date.valueOf(empleado.getFechaIngreso()));
			ps.setString(6, empleado.getCorreo());
			ps.setInt(7, empleado.getEstado());
			ps.setInt(8, empleado.getIdEmpleado());

			System.out.println("SQL: " + ps);

			// 4 Ejecutar el SQL
			salida = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (cn != null)
					cn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return salida;
	}

	public List<Empleado> filtraEmpleadoPorNombre(String nombre) {

		List<Empleado> lista = new ArrayList<Empleado>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			con = MySqlDBConexion.getConexion();
			String sql = "SELECT idEmpleado,nombre, apellido, area, fechaNacimiento,fechaIngreso,correo, estado FROM empleado WHERE nombre LIKE ? ";
			ps = con.prepareStatement(sql);
			ps.setString(1, "%" + nombre + "%");

			System.out.println("SQL: " + ps);

			rs = ps.executeQuery();

			while (rs.next()) {
				Empleado a = new Empleado();
				a.setIdEmpleado(rs.getInt("idEmpleado"));
				a.setNombre(rs.getString("nombre"));
				a.setApellido(rs.getString("apellido"));
				a.setArea(rs.getString("area"));
				a.setFechaNacimiento(rs.getDate("fechaNacimiento").toLocalDate());
				a.setFechaIngreso(rs.getDate("fechaIngreso").toLocalDate());
				a.setCorreo(rs.getString("correo"));
				a.setEstado(rs.getInt("estado"));
				lista.add(a);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return lista;
	}
	
	public Empleado buscarEmpleado(int idEmpleado) {

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Empleado a = new Empleado();
		try {
			con = MySqlDBConexion.getConexion();
			String sql = "SELECT idEmpleado, nombre, apellido, area, fechaNacimiento,fechaIngreso,correo, estado FROM empleado WHERE idEmpleado = ? ";
			ps = con.prepareStatement(sql);
			ps.setInt(1, idEmpleado);

			System.out.println("SQL: " + ps);

			rs = ps.executeQuery();
			if (rs.next()) {
				a.setIdEmpleado(rs.getInt("idEmpleado"));
				a.setNombre(rs.getString("nombre"));
				a.setApellido(rs.getString("apellido"));
				a.setArea(rs.getString("area"));
				a.setFechaNacimiento(rs.getDate("fechaNacimiento").toLocalDate());
				a.setFechaIngreso(rs.getDate("fechaIngreso").toLocalDate());
				a.setCorreo(rs.getString("correo"));
				a.setEstado(rs.getInt("estado"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return a;
	}

}
