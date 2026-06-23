<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<script src="js/bootstrap.js" type="text/javascript"></script>
<script src="js/bootstrap.bundle.js" type="text/javascript"></script>
<script src="js/bootstrap.esm.js" type="text/javascript"></script>
<script src="js/jquery-4.0.0.min.js" type="text/javascript"></script>
<script src="js/datatables.js" type="text/javascript"></script>
<script src="js/sweetalert2@11.js" type="text/javascript"></script>
  
<link href="css/bootstrap.css" rel="stylesheet">
<link href="css/bootstrap-grid.css" rel="stylesheet">
<link href="css/bootstrap-reboot.css" rel="stylesheet">
<link href="css/bootstrap-utilities.css" rel="stylesheet">
<link href="css/datatables.css" rel="stylesheet">

</head>
<body>

<div class="container">
    <h1>Matenimiento de Empleado (CRUD)</h1>
    <div class="row" style="margin-top: 4%;">
    	<div class="col-6">
    		<label for="nombre">Nombre</label> 
			<input type="text" class="form-control" id="nombre" name="nombre" placeholder="Ingrese el nombre" maxlength="30" >
    	</div>	
    </div>
    <div class="row" style="margin-top: 2%">
    	<div class="col-3"></div>
    	<div class="col-3">
    		<button class="btn btn-primary" type="button" id="btnFiltrar" style="width: 200px">Filtrar</button>
    	</div>
    	<div class="col-3">
    		<button class="btn btn-primary" type="button" style="width: 200px" onclick="abrirModal()">Registra</button>
    	</div>	
	</div>
	<div class="row" style="margin-top: 4%;">
		<div class="col-12">
			<table class="table table-striped" id="id_table">
				<thead>
					<tr>
						<th>Código</th>
						<th>Nombre</th>
						<th>Apellido</th>
						<th>Area</th>
						<th>Fecha de Nacimiento</th>
						<th>Fecha de Ingreso</th>
						<th>Correo</th>
						<th>Estado</th>
						<th></th>
						<th></th>
						<th></th>
					</tr>
				</thead>
			</table>
		</div>
	</div>    
</div>

<!-- 
	 ------------- INICIO MODAL DE REGISTRO -------------------- 
-->

<div class="modal fade" id="id_div_modal_registra" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Registro de Empleado</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"  aria-label="Cerrar"></button>
            </div>
            <div class="modal-body">
                <form id="id_form_registra">
                    <input type="hidden" name="metodo" value="REGISTRA">
                    <div class="row mb-3">
                        <label for="id_reg_nombre" class="col-md-3 col-form-label">Nombre</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_reg_nombre" name="nombre" placeholder="Ingrese el Nombre" type="text" maxlength="100">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label for="id_reg_apellido" class="col-md-3 col-form-label">Apellido</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_reg_apellido" name="apellido" placeholder="Ingrese el APELLIDO" type="text" maxlength="9">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label for="id_reg_area" class="col-md-3 col-form-label">Area</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_reg_area" name="area" placeholder="Ingrese el area" type="text" maxlength="100">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label for="id_reg_fecnac" class="col-md-3 col-form-label">Fecha Nacimiento</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_reg_fecnac" name="fecNac" type="date">
                        </div>
                        </div>
                          <div class="row mb-3">
                        <label for="id_reg_fecing" class="col-md-3 col-form-label">Fecha Ingreso</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_reg_fecing" name="fecIng" type="date">
                        </div>
                        </div>
                    <div class="row mb-3">
                        <label for="id_reg_correo" class="col-md-3 col-form-label">Correo</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_reg_correo" name="correo" placeholder="Ingrese el correo" type="email" maxlength="100">
                        </div>
                    </div>

                    <div class="text-center">
                        <button type="button" id="id_btn_registra"  class="btn btn-primary me-2">Registrar</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
<!-- 
	 ------------- FIN MODAL DE REGISTRO -------------------- 
-->


<!-- 
	 ------------- INICIO MODAL DE ACTUALIZAR -------------------- 
-->
	<div class="modal fade" id="id_div_modal_actualiza" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">

            <div class="modal-header">
                <h5 class="modal-title">Actualiza Empleado</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
            </div>

            <div class="modal-body">
                <form id="id_form_actualiza">
                    <input type="hidden" name="metodo" value="ACTUALIZA">
                    <input type="hidden" name="id" id="id">

                    <div class="row mb-3">
                        <label for="id_act_nombre" class="col-md-3 col-form-label"> Nombre </label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_nombre" name="nombre" placeholder="Ingrese el Nombre" type="text"maxlength="100">
                        </div>
                     </div>
                    <div class="row mb-3">
                        <label for="id_act_apellido" class="col-md-3 col-form-label">Apellido</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_apellido" name="apellido" placeholder="Ingrese el APELLIDO" type="text" maxlength="9">
                        </div>
                    </div>
                     <div class="row mb-3">
                        <label for="id_act_area" class="col-md-3 col-form-label">Area</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_area" name="area" placeholder="Ingrese el area" type="text" maxlength="100">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label for="id_act_fecnac" class="col-md-3 col-form-label"> Fecha Nacimiento </label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_fecnac" name="fecNac" type="date">
                        </div>
                        </div>
                          <div class="row mb-3">
                        <label for="id_act_fecing" class="col-md-3 col-form-label">Fecha Ingreso</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_fecing" name="fecIng" type="date">
                        </div>
                        </div>
                    <div class="row mb-3">
                        <label for="id_act_correo" class="col-md-3 col-form-label"> Correo </label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_correo" name="correo" placeholder="Ingrese el correo" type="email" maxlength="100">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label for="id_act_estado" class="col-md-3 col-form-label"> Estado </label>
                        <div class="col-md-9">
                            <select class="form-select" id="id_act_estado" name="estado">
                                <option value="">[Seleccione]</option>
                                <option value="1">Activo</option>
                                <option value="0">Inactivo</option>
                            </select>
                        </div>
                    </div>
                    <div class="text-center">
                        <button type="button" id="id_btn_actualiza" class="btn btn-primary me-2"> Actualizar </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
<!-- 
	 ------------- INICIO MODAL DE ACTUALIZAR -------------------- 
-->


<script type="text/javascript">
	$('#id_table').DataTable();

	$("#btnFiltrar").click(function (e) {
		console.log("click en filtrar");
		e.preventDefault(); //Evita que el formulario se envíe automáticamente
		
		let nombre = $('#nombre').val();
		console.log("nombre: " + nombre);
		
		//enviar los datos al controlador
		$.ajax({
			url: 'crudEmpleado',
			type: 'GET',
			data: {
				filtro: nombre,
				metodo: "LISTA"
			},
			success: function (response) {
				console.log(response);
				agregarGrilla(response);
			}
		});
	});	
	
	function agregarGrilla(lista){
		 $('#id_table').DataTable().clear();
		 $('#id_table').DataTable().destroy();
		 $('#id_table').DataTable({
				data: lista,
				language: IDIOMA,
				searching: true,
				ordering: true,
				processing: true,
				pageLength: 10,
				lengthChange: true,
				info:true,
				scrollY: 305,
		        scroller: {
		            loadingIndicator: true
		        },
				columns:[
					{data: "idEmpleado",className:'text-center'},
					{data: "nombre",className:'text-center'},
					{data: "apellido",className:'text-center'},
					{data: "area", className:'text-center'},
					{data: "fechaNacimiento", className:'text-center'},
					{data: "fechaIngreso", className:'text-center'},
					{data: "correo", className:'text-center'},
					{data: function(row, type, val, meta){
						return row.estado == 1 ? "Activo" : "Inactivo";  
					},className:'text-center'},
					{data: function(row, type, val, meta){
						return '<button type="button" class="btn btn-info btn-sm" onClick="verFormularioActualiza(\'' + meta.row +'\');">Editar</button>';  
					},className:'text-center'},
					{data: function(row, type, val, meta){
						return '<button type="button" class="btn btn-warning btn-sm" onClick="eliminacionLogica(\'' + row.idEmpleado +'\');" >E.Lógica</button>';
					},className:'text-center'},
					{data: function(row, type, val, meta){
						return '<button type="button" class="btn btn-danger btn-sm"  onClick="eliminacionFisica(\'' + row.idEmpleado +'\');" >E.Física</button>';
					},className:'text-center'},
				]                                     
		    });
	}
	
	var IDIOMA = {
			processing:"procesando...",
		    lengthMenu: "_MENU_ Registros por p&aacute;gina",
		    zeroRecords: "No existen registros",
		    info: "P&aacute;gina _PAGE_ de _PAGES_",
		    infoEmpty: "Sin registros",
		    infoFiltered: "(Filtro de _MAX_ registros)",
		    search: "Buscar:",
		    paginate: {
		        "first":      "Primero",
		        "last":       "Last",
		        "next":       "Siguiente",
		        "previous":   "Anterior"
		    }
		};
	
	function eliminacionLogica(idEmpleado){
		console.log("eliminacionLogica ==> ", idEmpleado);
		 $.ajax({
	          type: "POST",
	          url: "crudEmpleado", 
	          data: {"metodo":"ELIMINACION_LOGICA", "id":idEmpleado},
	          success: function(data){
	        	  console.log("data ==> ", data.datos);
	        	  agregarGrilla(data.datos);
	          },
	          error: function(){
	        	  Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
	          }
	    });
	}
	function eliminacionFisica(idEmpleado){
		 	Swal.fire({
		        title: '¿Está seguro?',
		        text: 'El empleado será eliminado permanentemente.',
		        icon: 'warning',
		        showCancelButton: true,
		        confirmButtonText: 'Sí, eliminar',
		        cancelButtonText: 'Cancelar'
		    }).then((result) => {
		        if (result.isConfirmed) {
			        	$.ajax({
			  	          type: "POST",
			  	          url: "crudEmpleado", 
			  	          data: {"metodo": "ELIMINACION_FISICA", "id":idEmpleado},
			  	          success: function(data){
			  	        	agregarGrilla(data.datos);
			  	        	Swal.fire({title: 'Mensaje',text: data.mensaje, icon: 'success' });
			  	          },
			  	          error: function(){
			  	        	Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
			  	          }
			  	        });
		        }

		    });
	}  
		        
	function abrirModal() {
	    const modal = new bootstrap.Modal( $('#id_div_modal_registra') );
	    modal.show();
	}	        
		        
	$("#id_btn_registra").click(function(){
	        $.ajax({
		          type: "POST",
		          url: "crudEmpleado", 
		          data: $('#id_form_registra').serialize(),
		          success: function(data){
		        	  Swal.fire({title: 'Mensaje',text: data.mensaje, icon: 'success' });
 		        	  agregarGrilla(data.datos);
		        	  const modal = bootstrap.Modal.getInstance(  $('#id_div_modal_registra') );
 		        	  modal.hide();
 		        	  $("#id_form_registra")[0].reset();
		          },
		          error: function(){
		        	  Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
		          }
	        });
	});	
	
	function verFormularioActualiza(indiceGrilla){
		// Obtener la fila seleccionada
	    const empleado = $('#id_table').DataTable().row(indiceGrilla).data();
		console.log(empleado);
		
	    // Cargar datos en el formulario
	    $("#id").val(empleado.idEmpleado);
	    $("#id_act_nombre").val(empleado.nombre);
	    $("#id_act_apellido").val(empleado.apellido);
	    $("#id_act_area").val(empleado.area);
	    $("#id_act_fecnac").val(empleado.fechaNacimiento);
	    $("#id_act_fecing").val(empleado.fechaIngreso);
	    $("#id_act_correo").val(empleado.correo);
	    $("#id_act_estado").val(empleado.estado);
	    
	    const modal = new bootstrap.Modal( $('#id_div_modal_actualiza') );
	    modal.show();
	    
	}
	
	$("#id_btn_actualiza").click(function(){
        $.ajax({
	          type: "POST",
	          url: "crudEmpleado", 
	          data: $('#id_form_actualiza').serialize(),
	          success: function(data){
	        	  Swal.fire({title: 'Mensaje',text: data.mensaje, icon: 'success' });
		          agregarGrilla(data.datos);
	        	  const modal = bootstrap.Modal.getInstance(  $('#id_div_modal_actualiza') );
		          modal.hide();
		          $("#id_form_actualiza")[0].reset();
	          },
	          error: function(){
	        	  Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
	          }
        });
});	
</script>



</body>
</html>

