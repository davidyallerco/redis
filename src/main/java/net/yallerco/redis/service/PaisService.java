package net.yallerco.redis.service;

import java.util.List;
import java.util.Optional;

import net.yallerco.redis.persistence.entity.Pais;

public interface PaisService {

	// Read
	public List<Pais> buscarTodos();

	public Pais buscarPorId(Long id);

	public Optional<Pais> buscarPorIdOptional(Long id);

	// Create
	public Pais crear(Pais pais);
	
	public Pais agregar(String nombrePais, String capital, String codigo);

	public void guardar(Pais pais);

	// Update
	public Pais actualizar(Pais pais);

	// Delete
	public void eliminar(Long id);

	public Pais eliminarPais(Long id);

	public Pais eliminadoLogico(Long id);

}
