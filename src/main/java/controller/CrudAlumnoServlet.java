package controller;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import entidad.Alumno;
import entidad.Respuesta;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.AlumnoModel;

@WebServlet("/crudAlumno")
public class CrudAlumnoServlet extends HttpServlet{
	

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
		AlumnoModel model = new AlumnoModel();
		List<Alumno> lstAlumno = model.filtraAlumnoPorNombre(filtro);
		
		//2 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonSalida = gson.toJson(lstAlumno);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//3 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}
	
	protected void registra(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String nombre = req.getParameter("nombre");
		String dni = req.getParameter("dni");
		String correo = req.getParameter("correo");
		String fechaNacimiento = req.getParameter("fecNac");

		System.out.println("Datos recibidos: " + nombre + " - " + dni + " - " + correo + " - " + fechaNacimiento);
		
		//2 Se registra alumno
		Alumno alumno = new Alumno();
		alumno.setNombre(nombre);
		alumno.setDni(dni);
		alumno.setCorreo(correo);
		alumno.setFechaNacimiento(java.time.LocalDate.parse(fechaNacimiento));
		
		//3 Crear un objeto AlumnoModel
		AlumnoModel model = new AlumnoModel();
		int salida = model.registraAlumno(alumno);
		
		String mensajeSalida = (salida > 0) ? "Alumno registrado correctamente (OK)" : "Error al registrar el alumno";
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Alumno> lstAlumno = model.filtraAlumnoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstAlumno);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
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
		String dni = req.getParameter("dni");
		String correo = req.getParameter("correo");
		String fechaNacimiento = req.getParameter("fecNac");
		String id = req.getParameter("id");
		String estado = req.getParameter("estado");
		
		System.out.println("Datos recibidos: " + id + " - " + nombre + " - " + dni + " - " + correo + " - " + fechaNacimiento );
		
		//2 Crear un objeto Alumno
		Alumno alumno = new Alumno();
		alumno.setIdAlumno(Integer.parseInt(id));
		alumno.setNombre(nombre);
		alumno.setDni(dni);
		alumno.setCorreo(correo);
		alumno.setFechaNacimiento(java.time.LocalDate.parse(fechaNacimiento));
		alumno.setEstado(Integer.parseInt(estado));
		
		//3 Actualiza Alumno
		AlumnoModel model = new AlumnoModel();
		int salida = model.actualizaAlumno(alumno);
		String mensajeSalida = (salida > 0) ? "Alumno actualizado correctamente (OK)" : "Error al actualizar el alumno";
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Alumno> lstAlumno = model.filtraAlumnoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstAlumno);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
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
		AlumnoModel model = new AlumnoModel();
		int salida = model.eliminaAlumno(Integer.parseInt(id));
		String mensajeSalida = (salida > 0) ? "Alumno de codigo " + id + " eliminado correctamente." : "Error al eliminar el alumno";
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Alumno> lstAlumno = model.filtraAlumnoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstAlumno);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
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
		AlumnoModel model = new AlumnoModel();
		Alumno objAlumno = model.buscarAlumno(Integer.parseInt(id));
		if (objAlumno.getEstado() == 1) {
			objAlumno.setEstado(0);
		}else {
			objAlumno.setEstado(1);
		}
		model.actualizaAlumno(objAlumno);
		
		//4 Se trae todos los alumnos para actualizar la grilla
		List<Alumno> lstAlumno = model.filtraAlumnoPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setDatos(lstAlumno);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}

	
}
