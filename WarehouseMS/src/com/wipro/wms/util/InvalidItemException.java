package com.wipro.wms.util;

import java.util.Arrays;

public class InvalidItemException extends Exception {
	public  InvalidItemException(String msg) {
		super(msg);
	}

	@Override
	public String toString() {
		return "InvalidItemException "+ getMessage();
	}

	
	
	
	

}
