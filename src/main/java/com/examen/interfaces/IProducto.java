package com.examen.interfaces;

import java.util.List;

import com.examen.modelo.TblProducto;


public interface IProducto {
	
	void registrarProdutco(TblProducto tblproducto);
	void actualizarProducto(TblProducto tblproducto);
	void eliminarProducto(TblProducto tblproducto);
	List<TblProducto> listaProductos();
	TblProducto buscarProducto(TblProducto tblproducto);

}
