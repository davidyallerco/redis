package net.yallerco.redis.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import net.yallerco.redis.constantes.CacheConstants;
import net.yallerco.redis.persistence.dao.PaisRepository;
import net.yallerco.redis.persistence.entity.Pais;
import net.yallerco.redis.service.PaisService;

@Service
public class PaisServiceImpl implements PaisService{
	
	@Autowired
	private PaisRepository paisRepository;

	//********* listar ************************
	@Override
	@Cacheable(value = CacheConstants.PAIS_CACHE_NAME)
	public List<Pais> buscarTodos() {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return paisRepository.findAll();
	}

	@Override
	@Cacheable(value = CacheConstants.PAIS_CACHE_NAME)
	public Pais buscarPorId(Long id) {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return paisRepository.findById(id).orElse(null);
	}
	
	@Override
	@Cacheable(value = CacheConstants.PAIS_CACHE_NAME)
	public Optional<Pais> buscarPorIdOptional(Long id) {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return paisRepository.findById(id);
	}

	//************crear ********************
	@CacheEvict(cacheNames = CacheConstants.PAIS_CACHE_NAME, allEntries = true)
	@Override
	public Pais crear(Pais pais) {
		return paisRepository.save(pais);
	}
	
	@Override
	@CacheEvict(cacheNames = CacheConstants.PAIS_CACHE_NAME, allEntries = true)
	public Pais agregar(String nombrePais, String capital, String codigo) {
		Pais pais = new Pais();
		pais.setPais(nombrePais);
		pais.setCapital(capital);
		pais.setCodigo(codigo);
		return paisRepository.save(pais);
	}
	
	@Override
	@CacheEvict(cacheNames = CacheConstants.PAIS_CACHE_NAME, allEntries = true)
	public void guardar(Pais pais) {
		paisRepository.save(pais);
	}
	
	//**********actualizar ***************
	
	
	
	@Override
	@CacheEvict(cacheNames = CacheConstants.PAIS_CACHE_NAME, allEntries = true)
	public Pais actualizar(Pais pais) {

		Optional<Pais> optionalPais = paisRepository.findById(pais.getId());

		if (optionalPais.isPresent()) {
			Pais retPais = optionalPais.get();
			BeanUtils.copyProperties(pais, retPais);
			return paisRepository.save(retPais);
		}
		return null;
	}

	//*************Eliminar******************
	
	@Override
	@CacheEvict(cacheNames = CacheConstants.PAIS_CACHE_NAME, allEntries = true)
	public void eliminar(Long id) {
		paisRepository.deleteById(id);
	}

	@Override
	@CacheEvict(cacheNames = CacheConstants.PAIS_CACHE_NAME, allEntries = true)
	public Pais eliminarPais(Long id) {
		Optional<Pais> paisOptional = paisRepository.findById(id);

        if (paisOptional.isPresent()) {
            Pais pais = paisOptional.get();
            paisRepository.deleteById(id);
            return pais;
        } else {
            // Manejo de la situación donde el país con el ID dado no se encuentra
            //throw new EntityNotFoundException("No se encontró el país con ID: " + id);
        	return null;
        }
	}
	
	@Override
	public Pais eliminadoLogico(Long id) {
//		Optional<Pais> optionalPais = paisRepository.findById(id);
//
//		if (optionalPais.isPresent()) {
//			Pais retPais = optionalPais.get();
//			retPais.setEstado("0");
//			return paisRepository.save(retPais);
//		}
		return null;
	}

	

	

}
