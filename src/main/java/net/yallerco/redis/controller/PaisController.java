package net.yallerco.redis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import net.yallerco.redis.persistence.entity.Pais;
import net.yallerco.redis.service.PaisService;

@RestController
@RequestMapping("/pais")
public class PaisController {

	@Autowired
	private PaisService paisService;
	

	// *************** Read ****************************

	// http://localhost:8030/proveedor/pais/listar
	@GetMapping("/listar")
	public List<Pais> buscarTodos() {
		return paisService.buscarTodos();
	}


	// http://localhost:8030/proveedor/pais/2
	@GetMapping("/{id}")
	public ResponseEntity<Pais> buscarPorId(@PathVariable("id") Long id) {
	    Pais pais = paisService.buscarPorId(id);
	    if (pais == null) {
	        return ResponseEntity.notFound().build(); // ✅ 404
	    }
	    return ResponseEntity.ok(pais); // ✅ 200 con datos
	}

	// http://localhost:8030/proveedor/pais/buscar/2
	@GetMapping(path = "/buscar/{id}", produces = { MediaType.APPLICATION_JSON_VALUE })
	public Pais buscarPorId2(@PathVariable("id") Long id) {
		return paisService.buscarPorIdOptional(id).orElse(null);
	}

	//http://localhost:8030/proveedor/pais/buscar?id=2
	@GetMapping("/buscar")
	public Pais buscarPorId3(@RequestParam("id") Long id) {
		return paisService.buscarPorId(id);
	}

	// ************** Create *********************
	
	//http://localhost:8030/proveedor/pais/agregar/EEUU/Washinton/US
	@PostMapping("/agregar/{nombrePais}/{capital}/{codigo}"/* path="", consumes={MediaType.APPLICATION_JSON_VALUE} */)
	public Pais agregar(
			@PathVariable("nombrePais") String nombrePais, 
			@PathVariable("capital") String capital,
			@PathVariable("codigo") String codigo
			){
		return paisService.agregar(nombrePais, capital,codigo);
	}
	//....vi tambien que funciona con GET pero para crear se debe usar POST

	//http://localhost:8030/proveedor/pais/crear
	// ingresar en body>raw> json :
	//  {"pais":"EEUU","capital":"Washinton","codigo":"US"} 
	@PostMapping("/crear"/* path="", consumes={MediaType.APPLICATION_JSON_VALUE} */)
	public Pais add(@RequestBody Pais pais) {
		return paisService.crear(pais);
	}

	@PostMapping("guardar")
	public void guardar(Pais pais) {
		paisService.guardar(pais);
	}
	// ************** Update *******************
	
	//  http://localhost:8030/proveedor/pais/3
	/**  
	{
	"pais":"PaisNuevo",
    "capital":"CapitalNueva",
    "codigo":"CP"
	}
	**/
	@PutMapping("/{id}")
	public Pais actualizar(@PathVariable("id") Long id, @RequestBody Pais pais) {
		pais.setId(id);
		return paisService.actualizar(pais);
	}
	
	@PutMapping
	public Pais actualizar(@RequestBody Pais pais) {
		return paisService.actualizar(pais);
	}


	// ************* Delete *****************************

	// http://localhost:8030/proveedor/pais/eliminar/1
	@DeleteMapping("/eliminar/{id}")
	public void eliminar(@PathVariable("id") Long id) {
		paisService.eliminar(id);
	}

	// http://localhost:8030/proveedor/pais/eliminar2/6
	@DeleteMapping("/eliminar2/{id}")
	public Pais eliminarPais(@PathVariable("id") Long id) {
		return paisService.eliminarPais(id);
	}

	
	

}
