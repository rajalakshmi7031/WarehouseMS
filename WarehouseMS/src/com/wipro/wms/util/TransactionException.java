package com.wipro.wms.util;

public class TransactionException extends Exception {
   public TransactionException(String msg) {
	   super(msg);
   }

   @Override
   public String toString() {
	return "TransactionException "+getMessage();
   }
   
}
