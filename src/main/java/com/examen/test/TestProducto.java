package com.examen.test;

import com.examen.modelo.TblProducto;


import java.util.Date;
import java.util.List;

import com.examen.dao.ProductoDao;
public class TestProducto {

	public static void main(String[] args) {
		
		//Agregar Producto
		
		/*ProductoDao crud = new ProductoDao();
		TblProducto emp = new TblProducto();
		
		emp.setNOMBRET2("Arroz");
		emp.setPRECIOT2(5.90);
		emp.setCANTIDADT2(18);
		emp.setNROLOTET2("123");
		emp.setDESCRIPCIONT2("Arroz Piurano");
		emp.setESTADOT2("Activo");
		
		Date fecha = new Date();
		Date fechasql = new Date(fecha.getTime());
		
		emp.setFECHAVENCIMT2(fechasql);
		emp.setFECHAFABRIT2(fechasql);
		
		crud.registrarProdutco(emp);*/
		
		
		//Actualizar Producto
		
	/*	ProductoDao crud = new ProductoDao();
		TblProducto emp = new TblProducto();
		
		emp.setIDPRODUCTOT2(1);
		emp.setNOMBRET2("Arroz");
		emp.setPRECIOT2(11.50);
		emp.setCANTIDADT2(50);
		emp.setNROLOTET2("123");
		emp.setDESCRIPCIONT2("Arroz Piurano");
		emp.setESTADOT2("Activo");
		
		Date fecha = new Date();
		Date fechasql = new Date(fecha.getTime());
		
		emp.setFECHAVENCIMT2(fechasql);
		emp.setFECHAFABRIT2(fechasql);
		
		crud.actualizarProducto(emp);
		*/
		
		//Eliminar Produtco
		
		ProductoDao crud = new ProductoDao();
		TblProducto emp = new TblProducto();
		
		emp.setIDPRODUCTOT2(4);
		
		crud.eliminarProducto(emp);
		
		
		//Listar Productos
		
		/*ProductoDao crud = new ProductoDao();
		TblProducto emp = new TblProducto();
		
		
		List<TblProducto> listadoProducto = crud.listaProductos();
		
		for(TblProducto lista : listadoProducto){
			
			System.out.println("IdProducto : " + lista.getIDPRODUCTOT2() + "Nombre : " + lista.getNOMBRET2() + "Precio : " + lista.getPRECIOT2()
			+ "Cantidad : " + lista.getCANTIDADT2() + "NroLote : " + lista.getNROLOTET2() + "Descripcion : " + lista.getDESCRIPCIONT2() +
			"Estado : " + lista.getESTADOT2() + "FechaVencimiento : " + lista.getFECHAVENCIMT2() + "FechaFabricacion : " + lista.getFECHAFABRIT2()
			
					
					);
			
		
			
		}*/
		
		

	}

}
