package com.gabriel.spring3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;


@RestController
@CrossOrigin("*")
@SpringBootApplication
public class Spring3Application {

	public static void main(String[] args) {
		SpringApplication.run(Spring3Application.class, args);
	}

	// Crear un conector
	@Autowired
	private ProductoRepository conector_productos;

	// Crear ruta http://localhost:8080/api/productos
	@GetMapping("/api/productos")
	public HashMap<String, Object> productos()
	{
		// Obtener los datos
		// Crear una lista de Producto vacia
		List<Producto> productos = new ArrayList<>();
		productos = conector_productos.findAll();

		// Crear un json vacio
		HashMap<String, Object> datos = new HashMap<>();
		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos correctamente");
		datos.put("productos", productos);

		return datos;
	}


	// Crear ruta http://localhost:8080/api/productos/1
	@GetMapping("/api/productos/{id}")
	public HashMap<String, Object> productosxid(@PathVariable int id)
	{


		Optional<Producto> producto;

		producto = conector_productos.findById(id);

		HashMap<String, Object> datos = new HashMap<>();

		datos.put("producto", producto);
		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos correctamente");

		return datos;
	}


	// Crear ruta POST http://localhost:8080/api/productos
	@PostMapping("/api/productos")
	public HashMap<String, Object> crear_producto(@RequestBody Producto producto)
	{
		// Json de respuesta
		HashMap<String, Object> datos = new HashMap<>();

		try
		{
			conector_productos.save(producto);
			datos.put("status", 201);
			datos.put("mensaje", "Producto creado correctamente");
			datos.put("producto", producto);
			return datos;
		}
		catch (Throwable error)
		{
			datos.put("status", 500);
			datos.put("mensaje", "Error al crear producto");
			datos.put("error", error.getMessage());
			return datos;
		}
	}

	// Conector de ventas
	@Autowired
	private VentaRepository conector_ventas;

	// Crear ruta http://localhost:8080/api/ventas
	@GetMapping("/api/ventas")
	public HashMap<String, Object> ventas()
	{
		// Crear lista de ventas vacío
		List<Venta> ventas = new ArrayList<>();

		// Obtener todas las ventas
		ventas = conector_ventas.findAll();

		// Generar un json como respuesta
		HashMap<String, Object> datos = new HashMap<>();

		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos correctamente");
		datos.put("ventas", ventas);

		return datos;
	}


	// Crear ruta http://localhost:8080/api/areatriangulo2?base=4&altura=6
	@GetMapping("/api/areatriangulo2")
	public HashMap<String, Object> areatriangulo2(@RequestParam double base, @RequestParam float altura)
	{
		double area = base * altura / 2;
		// Declarar un json vacio
		HashMap<String , Object> datos = new HashMap<>();
		datos.put("area", area);
		datos.put("status", 200);
		datos.put("mensaje", "Cálculo realizado correctmente");

		return datos;

	}

	// Crear ruta http://localhost:8080/api/areacirculo2?radio=2
	@GetMapping("/api/areacirculo2")
	public HashMap<String, Object> areacirculo2(@RequestParam double radio)
	{
		double pi=3.1416;
		double area=pi*(radio*radio);
		HashMap<String, Object> datos = new HashMap<>();
		datos.put("El area del circulo es: ", area);
		datos.put("Mensaje", "Calculo realizado");
		datos.put("Status", 200);
		return datos;
	}

	// Crear ruta http://localhost:8080/api/volumenesfera2?radio=2
	@GetMapping("/api/volumenesfera2")
	public HashMap<String, Object> volumenesfera2(@RequestParam double radio)
	{

		double pi=3.14;
		double area=4*pi*(radio*radio)/3;
		HashMap<String, Object> datos = new HashMap<>();
		datos.put("El area de la esfera  es: ", area);
		datos.put("Mensaje", "Calculo realizado");
		datos.put("Status", 200);
		return datos;
	}


	// Crear ruta http://localhost:8080/api/volumencubo2?lado=3
	@GetMapping("/api/volumencubo2")
	public HashMap<String, Object> volumencubo(@RequestParam int lado)
	{
		int volumen = lado * lado * lado;
		HashMap<String, Object> datos = new HashMap<>();
		datos.put("El volumen del cubo es:", volumen);
		datos.put("Mensaje", "Calculo realizado");
		datos.put("Status", 200);
		return datos;
	}

	// Crear ruta http://localhost:8080/api/aguinaldo2?sueldodiario=500&diastrabajados=300
	@GetMapping("/api/aguinaldo2")
	public HashMap<String, Object> aguinaldo(@RequestParam double sueldodiario, @RequestParam int diastrabajados)
	{
		double iva = (((sueldodiario*15)/365)*diastrabajados)*0.016;
		double aguinaldo = ((sueldodiario*15)/365)*diastrabajados-iva;

		HashMap<String, Object> datos = new HashMap<>();
		datos.put("Sueldo diario", sueldodiario);
		datos.put("dias trabajados", diastrabajados);
		datos.put("iva", iva);
		datos.put("aguinaldo", aguinaldo);

		return datos;
	}

	// Crear ruta http://localhost:8080/api/usuarios/1
	@GetMapping("/api/usuarios/{id}")
	public HashMap<String, Object> usuariosxid(@PathVariable int id)
	{
		HashMap<String, Object> datos = new HashMap<>();

		datos.put("id del usuario", id);
		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos correctamente");

		return datos;
	}


	// Crear ruta http://localhost:8080/api/usuarios
	@GetMapping("/api/usuarios")
	public List<HashMap<String, Object>> usuarios()
	{
		// Declarar una lista vacia de json
		List<HashMap<String, Object>> alumnos = new ArrayList<>();

		// Declarar un objeto json vacío
		HashMap<String, Object> alumno1 = new HashMap<>();

		// Llenar el objeto json con datos de un alumno
		// id, nombre, matricula, carrera
		alumno1.put("id", 1);
		alumno1.put("nombre", "Leocadio");
		alumno1.put("matricula", "2022212865");
		alumno1.put("carrera", "ISC");

		// Insertar el json alumno1 en la lista de alumnos vacia
		alumnos.add(alumno1);

		// Regresar la lista de alumnos
		return  alumnos;

	}




	@PostMapping("/productos")
	public HashMap<String, Object> crear(@RequestBody Producto producto)
	{
		HashMap<String, Object> datos = new HashMap<>();

		try {

			conector_productos.save(producto);

			datos.put("status", 201);
			datos.put("mensaje", "Registro creado exitosamente");
			datos.put("producto", producto);

			return datos;

		}
		catch (Throwable error)
		{
			datos.put("status", 500);
			datos.put("mensaje", "Error al registrar producto");
			datos.put("error", error.getMessage());

			return datos;
		}



	}


	// Crear ruta DELETE http://localhost:8080/api/productos
	@DeleteMapping("/api/productos/{id}")
	public HashMap<String, Object> eliminar_producto(@PathVariable int id)
	{
		HashMap<String, Object> datos = new HashMap<>();

		try {

			conector_productos.deleteById(id);

			datos.put("status", 200);
			datos.put("mensaje", "Registro eliminado exitosamente");

			return datos;

		}
		catch (Throwable error)
		{
			datos.put("status", 500);
			datos.put("mensaje", "Error al eliminar producto");
			datos.put("error", error.getMessage());

			return datos;
		}

	}

	// Crear ruta PUT http://localhost:8080/api/productos
	@PutMapping("/api/productos/{id}")
	public HashMap<String, Object> actualizar_producto(@PathVariable int id, @RequestBody Producto producto_nuevo)
	{
		HashMap<String, Object> datos = new HashMap<>();

		try {

			Producto producto = conector_productos.findById(id).orElseThrow();

			producto.setNombre(producto_nuevo.getNombre());

			datos.put("status", 200);
			datos.put("mensaje", "Registro eliminado exitosamente");

			return datos;

		}
		catch (Throwable error)
		{
			datos.put("status", 500);
			datos.put("mensaje", "Error al eliminar producto");
			datos.put("error", error.getMessage());

			return datos;
		}

	}



	// ============================
	// ============================
	// ============= PROYECTO RED SOCIAL
	// ============================
	// ============================

	@Autowired
	private UsuarioRepository conector_usuarios;

	// Crear ruta http://localhost:8080/api/usuarios2
	@GetMapping("/api/usuarios2")
	public HashMap<String, Object> obtener_usuarios2()
	{
		List<Usuario> usuarios = new ArrayList<>();

		usuarios = conector_usuarios.findAll();

		HashMap<String, Object> datos = new HashMap<>();

		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos correctamente");
		datos.put("usuarios", usuarios);

		return datos;

	}


	@Autowired
	private PostRepository conector_post;

	// Crear ruta http://localhost:8080/api/post
	@GetMapping("/api/post")
	public HashMap<String, Object> obtener_post()
	{
		List<Post> post = new ArrayList<>();

		post = conector_post.findAll();

		HashMap<String, Object> datos = new HashMap<>();

		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos correctamente");
		datos.put("post", post);

		return datos;

	}


	// Crear ruta http://localhost:8080/api/post/1
	@GetMapping("/api/post/{id}")
	public HashMap<String, Object> obtener_postxid(@PathVariable int id)
	{
		// Obtener un post por su id
		Post post = conector_post.findById(id).orElseThrow();

		// Crear un json vacío
		HashMap<String, Object> datos = new HashMap<>();

		// Agregar los datos de respuesta al json
		datos.put("status", 200);
		datos.put("mensje", "Datos obtenidos correctamente");
		datos.put("post", post);

		return datos;

	}

	// Crear ruta http://localhost:8080/api/usuarios/1/post
	@GetMapping("/api/usuarios/{id}/post")
	public HashMap<String, Object> obtener_post_xidusuario(@PathVariable int id)
	{
		// Obtener un post por su id
		List<Post> post = conector_post.findByUsuarioId(id);

		// Crear un json vacío
		HashMap<String, Object> datos = new HashMap<>();

		// Agregar los datos de respuesta al json
		datos.put("status", 200);
		datos.put("mensje", "Datos obtenidos correctamente");
		datos.put("post", post);

		return datos;

	}


	// Crear ruta http://localhost:8080/api/post/1/comentarios
	@GetMapping("/api/post/{id}/comentarios")
	public HashMap<String, Object> obtener_comentarios_xidpost(@PathVariable int id)
	{
		List<Comentario> comentarios = conector_comentarios.findByPostId(id);

		// Crear un json vacío
		HashMap<String, Object> datos = new HashMap<>();

		// Agregar los datos de respuesta al json
		datos.put("status", 200);
		datos.put("mensje", "Datos obtenidos correctamente");
		datos.put("comentarios", comentarios);

		return datos;

	}





	@Autowired
	private ComentarioRepository conector_comentarios;

	// Crear ruta http://localhost:8080/api/comentarios
	@GetMapping("/api/comentarios")
	public HashMap<String, Object> obtener_comentarios()
	{
		List<Comentario> comentarios = new ArrayList<>();

		comentarios = conector_comentarios.findAll();

		HashMap<String, Object> datos = new HashMap<>();

		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos correctamente");
		datos.put("comentarios", comentarios);

		return datos;

	}


	// Crear conector
	@Autowired
	private ClienteRepository conector_clientes;

	// Crear ruta http://localhost:8080/api/clientes
	@GetMapping("/api/clientes")
	public HashMap<String, Object> obtener_clientes()
	{
		// Lista de clientes vacia
		List<Cliente> clientes = new ArrayList<>();

		// Obtener los clientes usando el conector
		clientes = conector_clientes.findAll();

		// Crear json vacio
		HashMap<String, Object> datos = new HashMap<>();

		// insertar campos necesarios al json
		datos.put("status", 200);
		datos.put("mensaje", "Datos obtenidos exitosamente");
		datos.put("clientes", clientes);

		// Regresar el json al usuario
		return datos;
	}

}
