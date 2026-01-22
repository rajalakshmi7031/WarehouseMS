package com.wipro.wms.util;

public class InvalidLocationException extends Exception{
	public InvalidLocationException(String msg) {
		super(msg);
	}

	@Override
	public String toString() {
		return "InvalidLocationException "+getMessage();
	}
	
	

}
