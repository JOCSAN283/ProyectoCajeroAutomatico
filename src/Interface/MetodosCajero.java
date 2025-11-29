package Interface;

import java.util.List;
import Model.Clientes;

public interface MetodosCajero {
	
	//Metodos:
		//1--procedimientos
		//2--Funciones
	
	public void altaCliente(Clientes cliente);
	
    
	public List<Clientes> mostrarClientes();
	
    public Clientes buscarPorNumCuenta(int numCuenta);
    
    public void deposito(int numCuenta, float cantidad);
    
    public void retiro(int numCuenta, float cantidad);
    
    public void eliminarCliente(int numCuenta);
    
    public void editarCliente(int numCuenta, String nuevoNombre, String nuevoCorreo);

}
