package com.wipro.wms.util;

public class InsufficientStockException extends Exception{
	public InsufficientStockException(String msg) {
		super(msg);
	}

	@Override
	public String toString() {
		return "InsufficientStockException "+getMessage();
	}
	
	

}
