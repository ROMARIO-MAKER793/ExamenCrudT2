package com.examen.modelo;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="tbl_productot2")
public class TblProducto {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private int IDPRODUCTOT2;
	private String NOMBRET2;
	private double PRECIOT2;
	private double CANTIDADT2;
	private String NROLOTET2;
	private String DESCRIPCIONT2;
	private String ESTADOT2;
	private Date FECHAVENCIMT2;
	private Date FECHAFABRIT2;
	
	
	public TblProducto() {
		//super();
	}


	public TblProducto(int iDPRODUCTOT2, String nOMBRET2, double pRECIOT2, double cANTIDADT2, String nROLOTET2,
			String dESCRIPCIONT2, String eSTADOT2, Date fECHAVENCIMT2, Date fECHAFABRIT2) {
		super();
		IDPRODUCTOT2 = iDPRODUCTOT2;
		NOMBRET2 = nOMBRET2;
		PRECIOT2 = pRECIOT2;
		CANTIDADT2 = cANTIDADT2;
		NROLOTET2 = nROLOTET2;
		DESCRIPCIONT2 = dESCRIPCIONT2;
		ESTADOT2 = eSTADOT2;
		FECHAVENCIMT2 = fECHAVENCIMT2;
		FECHAFABRIT2 = fECHAFABRIT2;
	}


	public int getIDPRODUCTOT2() {
		return IDPRODUCTOT2;
	}


	public void setIDPRODUCTOT2(int iDPRODUCTOT2) {
		IDPRODUCTOT2 = iDPRODUCTOT2;
	}


	public String getNOMBRET2() {
		return NOMBRET2;
	}


	public void setNOMBRET2(String nOMBRET2) {
		NOMBRET2 = nOMBRET2;
	}


	public double getPRECIOT2() {
		return PRECIOT2;
	}


	public void setPRECIOT2(double pRECIOT2) {
		PRECIOT2 = pRECIOT2;
	}


	public double getCANTIDADT2() {
		return CANTIDADT2;
	}


	public void setCANTIDADT2(double cANTIDADT2) {
		CANTIDADT2 = cANTIDADT2;
	}


	public String getNROLOTET2() {
		return NROLOTET2;
	}


	public void setNROLOTET2(String nROLOTET2) {
		NROLOTET2 = nROLOTET2;
	}


	public String getDESCRIPCIONT2() {
		return DESCRIPCIONT2;
	}


	public void setDESCRIPCIONT2(String dESCRIPCIONT2) {
		DESCRIPCIONT2 = dESCRIPCIONT2;
	}


	public String getESTADOT2() {
		return ESTADOT2;
	}


	public void setESTADOT2(String eSTADOT2) {
		ESTADOT2 = eSTADOT2;
	}


	public Date getFECHAVENCIMT2() {
		return FECHAVENCIMT2;
	}


	public void setFECHAVENCIMT2(Date fECHAVENCIMT2) {
		FECHAVENCIMT2 = fECHAVENCIMT2;
	}


	public Date getFECHAFABRIT2() {
		return FECHAFABRIT2;
	}


	public void setFECHAFABRIT2(Date fECHAFABRIT2) {
		FECHAFABRIT2 = fECHAFABRIT2;
	}
	
	
	
	

}
