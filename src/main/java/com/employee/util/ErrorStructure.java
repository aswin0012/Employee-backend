package com.employee.util;

public class ErrorStructure {
	
	private int status;
	private String rootcause;
	private String message;
	
	
	public ErrorStructure(int status, String rootcause, String message) {
		super();
		this.status = status;
		this.rootcause = rootcause;
		this.message = message;
	}


	public int getStatus() {
		return status;
	}


	public void setStatus(int status) {
		this.status = status;
	}


	public String getRootcause() {
		return rootcause;
	}


	public void setRootcause(String rootcause) {
		this.rootcause = rootcause;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}


	public ErrorStructure() {
		super();
	}

	
	
}
