package lepackage.error;

public class UserSuperException extends Exception {

	private static final long serialVersionUID = -7116772006138112929L;
	private int errorcode;		
	
	public UserSuperException(int errorcode) {
		this.errorcode = errorcode;
	}

	public int getErrorcode() {
		return errorcode;		
	}

}
