package Model;

public class Clientes {

	
	//Declaracion de variables
    private int numCuenta;
    private String nombre;
    private String correo;
    private float saldo;
    private boolean estatus;
    
    
    
    //Atributos clase cliente
	public Clientes(int numCuenta, String nombre, String correo, float saldo, boolean estatus) {
		this.numCuenta = numCuenta;
		this.nombre = nombre;
		this.correo = correo;
		this.saldo = 0;
		this.estatus = estatus;	
		
	}
	
	
	// toString
	@Override
	public String toString() {
		return "Principal [numCuenta=" + numCuenta + ", nombre=" + nombre + ", correo=" + correo + ", saldo=" + saldo
				+ ", estatus=" + estatus + "]";
	}


    //Encapsulamiento get y set
	public int getNumCuenta() {
		return numCuenta;
	}


	public void setNumCuenta(int numCuenta) {
		this.numCuenta = numCuenta;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getCorreo() {
		return correo;
	}


	public void setCorreo(String correo) {
		this.correo = correo;
	}


	public float getSaldo() {
		return saldo;
	}


	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}


	public boolean isEstatus() {
		return estatus;
	}


	public void setEstatus(boolean estatus) {
		this.estatus = estatus;
	}
	
    
}


