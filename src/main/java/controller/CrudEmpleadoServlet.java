package controller;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import entidad.Empleado;
import entidad.Respuesta;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.EmpleadoModel;

@WebServlet("/crudEmpleado")
public class CrudEmpleadoServlet extends HttpServlet{
	

	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String metodo = req.getParameter("metodo");
		switch (metodo) { 
			case "LISTA": 				{	lista(req, resp); 		} break;
			case "REGISTRA": 			{	registra(req, resp); 	} break;
			case "ACTUALIZA": 			{	actualiza(req, resp); 	} break;
			case "ELIMINACION_FISICA": 	{	eliminacionFisica(req, resp); 	} break;
			case "ELIMINACION_LOGICA": 	{	eliminacionLogica(req, resp); 	} break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + metodo);
		}
	}

	protected void lista(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Filtramos en la base de datos
		String filtro = req.getParameter("filtro");
		EmpleadoModel model = new EmpleadoModel();
		List<Empleado> lstEmpleado = model.filtraEmpleadoPorNombre(filtro);
		
		//2 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder()
			    .registerTypeAdapter(java.time.LocalDate.class, (com.google.gson.JsonSerializer<java.time.LocalDate>) (src, typeOfSrc, context) -> new com.google.gson.JsonPrimitive(src.toString()))
			    .setPrettyPrinting()
			    .create();
		String jsonSalida = gson.toJson(lstEmpleado);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//3 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}
	
	protected void registra(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String nombre = req.getParameter("nombre");
		String apellido = req.getParameter("apellido");
		String area = req.getParameter("area");
		String fechaNacimiento = req.getParameter("fecNac");
		String fechaIngreso = req.getParameter("fecIng");
		String correo = req.getParameter("correo");

		System.out.println("Datos recibidos: " + nombre + " - " + apellido + " - " + area + " - " + fechaNacimiento+ " - "+ fechaIngreso + " - " + correo);
		
		//2 Se registra alumno
		Empleado empleado = new Empleado();
		empleado.setNombre(nombre);
		empleado.setApellido(apellido);
		empleado.setArea(area);
		empleado.setCorreo(correo);
		empleado.setFechaNacimiento(java.time.LocalDate.parse(fechaNacimiento));
		empleado.setFechaIngreso(java.time.LocalDate.parse(fechaIngreso));
		empleado.setCorreo(correo);
		
		//3 Crear un objeto AlumnoModel
		EmpleadoModel model = new EmpleadoModel();
		int salida = model.registraEmpleado(empleado);
		
		String mensajeSalida = (salida > 0) ? "Empleado registrado correctamente (OK)" : "Error al registrar el empleado";
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Empleado> lstEmpleado = model.filtraEmpleadoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstEmpleado);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder()
			    .registerTypeAdapter(java.time.LocalDate.class, (com.google.gson.JsonSerializer<java.time.LocalDate>) (src, typeOfSrc, context) -> new com.google.gson.JsonPrimitive(src.toString()))
			    .setPrettyPrinting()
			    .create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}
	protected void actualiza(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String nombre = req.getParameter("nombre");
		String apellido= req.getParameter("apellido");
		String area = req.getParameter("area");
		String fechaNacimiento = req.getParameter("fecNac");
		String fechaIngreso = req.getParameter("fecIng");
		String id = req.getParameter("id");
		String correo = req.getParameter("correo");
		String estado = req.getParameter("estado");
		
		System.out.println("Datos recibidos: " + id + " - "+ nombre + " - " + apellido + " - " + area + " - " + fechaNacimiento+ " - "+ fechaIngreso + " - " + correo);
		
		//2 Crear un objeto Alumno
		Empleado empleado = new Empleado();
		empleado.setNombre(nombre);
		empleado.setApellido(apellido);
		empleado.setArea(area);
		empleado.setFechaNacimiento(java.time.LocalDate.parse(fechaNacimiento));
		empleado.setFechaIngreso(java.time.LocalDate.parse(fechaIngreso));
		empleado.setCorreo(correo);
		empleado.setEstado(Integer.parseInt(estado));
		empleado.setIdEmpleado(Integer.parseInt(id));
		
		//3 Actualiza Alumno
		EmpleadoModel model = new EmpleadoModel();
		int salida = model.actualizaEmpleado(empleado);
		String mensajeSalida = (salida > 0) ? "Empleado actualizado correctamente (OK)" : "Error al actualizar el empleado";
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Empleado> lstAlumno = model.filtraEmpleadoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstAlumno);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder()
			    .registerTypeAdapter(java.time.LocalDate.class, (com.google.gson.JsonSerializer<java.time.LocalDate>) (src, typeOfSrc, context) -> new com.google.gson.JsonPrimitive(src.toString()))
			    .setPrettyPrinting()
			    .create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}
	protected void eliminacionFisica(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String id = req.getParameter("id");
		System.out.println("Datos recibidos: " + id);
		
		//2 Se elimina Alumno
		EmpleadoModel model = new EmpleadoModel();
		int salida = model.eliminaEmpleado(Integer.parseInt(id));
		String mensajeSalida = (salida > 0) ? "Empleado de codigo " + id + " eliminado correctamente." : "Error al eliminar el empleado";
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Empleado> lstEmpleado = model.filtraEmpleadoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstEmpleado);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder()
			    .registerTypeAdapter(java.time.LocalDate.class, (com.google.gson.JsonSerializer<java.time.LocalDate>) (src, typeOfSrc, context) -> new com.google.gson.JsonPrimitive(src.toString()))
			    .setPrettyPrinting()
			    .create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}

	
	protected void eliminacionLogica(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String id = req.getParameter("id");
		System.out.println("Datos recibidos: " + id);
		
		//2 Se elimina Alumno
		EmpleadoModel model = new EmpleadoModel();
		Empleado objEmpleado = model.buscarEmpleado(Integer.parseInt(id));
		if (objEmpleado.getEstado() == 1) {
			objEmpleado.setEstado(0);
		}else {
			objEmpleado.setEstado(1);
		}
		model.actualizaEmpleado(objEmpleado);
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Empleado> lstEmpleado = model.filtraEmpleadoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setDatos(lstEmpleado);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder()
			    .registerTypeAdapter(java.time.LocalDate.class, (com.google.gson.JsonSerializer<java.time.LocalDate>) (src, typeOfSrc, context) -> new com.google.gson.JsonPrimitive(src.toString()))
			    .setPrettyPrinting()
			    .create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}

	
}
