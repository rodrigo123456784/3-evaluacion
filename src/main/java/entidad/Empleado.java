package entidad;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Empleado {

	private int idEmpleado;
	private String nombre;
	private String apellido;
	private String area;
	private LocalDate fechaNacimiento;
	private String fechaNacimientoStr;
	private LocalDate fechaIngreso;
	private String fechaIngresoStr;
	private String correo;
	private int estado;
}
