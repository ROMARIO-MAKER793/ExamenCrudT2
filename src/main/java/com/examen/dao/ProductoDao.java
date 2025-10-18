package com.examen.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.examen.interfaces.IProducto;
import com.examen.modelo.TblProducto;


public class ProductoDao implements IProducto{

	@Override
	public void registrarProdutco(TblProducto tblproducto) {
		
		EntityManagerFactory  conex = Persistence.createEntityManagerFactory("ExamenT2"); 
		
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		
		em.persist(tblproducto);
		
		em.getTransaction().commit();
		
		em.close();
		
		System.out.println("Se agrego el Producto correctamente a la BD****");
		
	}

	@Override
	public void actualizarProducto(TblProducto tblproducto) {
		
		EntityManagerFactory  conex = Persistence.createEntityManagerFactory("ExamenT2"); 
		
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		
		em.merge(tblproducto);
		
		em.getTransaction().commit();
		
		em.close();
		
		System.out.println("Se actualizo el Producto correctamente en la BD***");
		
	}

	@Override
	public void eliminarProducto(TblProducto tblproducto) {
		
		EntityManagerFactory  conex = Persistence.createEntityManagerFactory("ExamenT2"); 
		
		EntityManager em = conex.createEntityManager();
		
		em.getTransaction().begin();
		
		TblProducto elim = em.merge(tblproducto);
		
		em.remove(elim);
		
		em.getTransaction().commit();
		
		em.close();
		
		System.out.println("Se Elimino el Producto correctamente en la BD***");
	}

	@Override
	public List<TblProducto> listaProductos() {
		
		// Establecemos conexion con la unidad de persistencia
		
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("ExamenT2");
		
		// Manejador de Entidades
		
		EntityManager em = conex.createEntityManager();
		
		// Realizamos el proceso
			// Iniciar la transaccion
		
		em.getTransaction().begin();
		
		// Aplicamos JPQL se basa en entidades
		
		List<TblProducto> listado = em.createQuery("select e from TblProducto e", TblProducto.class).getResultList();
		
		// Confirmamos
		
		em.getTransaction().commit();
		
		// Cerramos
		
		em.close();
		
		
		return listado;
	}

	@Override
	public TblProducto buscarProducto(TblProducto tblproducto) {
			

		EntityManagerFactory conex = Persistence.createEntityManagerFactory("ExamenT2");
			
			// Manejador de Entidades segun la unidad de persistencia
			
			EntityManager em = conex.createEntityManager();
			
			// Realizamos el proceso
			
			// Iniciar la transaccion
			
			em.getTransaction().begin();
			
			TblProducto buscar =  em.find(TblProducto.class  , tblproducto.getIDPRODUCTOT2() );
			
			em.getTransaction().commit();
			
			em.close();
			
			
			return buscar;
	}

}
