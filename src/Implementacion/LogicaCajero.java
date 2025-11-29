package Implementacion;


import java.util.ArrayList;
import java.util.List;
import Interface.MetodosCajero;
import Model.Clientes;


public class LogicaCajero implements MetodosCajero {
	  private List<Clientes> lista = new ArrayList<>();

	    @Override
	    public void altaCliente(Clientes cliente) {
	    	// TODO Auto-generated method stub
	    	
	        for (Clientes c : lista) {
	            if (c.getNumCuenta() == cliente.getNumCuenta()) {
	                System.out.println("Ya existe un cliente con ese número de cuenta");
	                return;
	            }
	        }
	        lista.add(cliente);
	        System.out.println("Cliente registrado correctamente");
	    }

	    @Override
	    public List<Clientes> mostrarClientes() {
	    	// TODO Auto-generated method stub
	        return lista;
	    }

	    @Override
	    public Clientes buscarPorNumCuenta(int numCuenta) {
	    	// TODO Auto-generated method stub
	    	
	        for (Clientes c : lista) {
	            if (c.getNumCuenta() == numCuenta) {
	                return c;
	            }
	        }
	        return null;
	    }

	    @Override
	    public void deposito(int numCuenta, float cantidad) {
	    	// TODO Auto-generated method stub
	    	
	        if (cantidad <= 0) {
	            System.out.println("El depósito debe ser mayor a $0");
	            return;
	        }
	        Clientes cliente = buscarPorNumCuenta(numCuenta);
	        if (cliente != null) {
	            cliente.setSaldo(cliente.getSaldo() + cantidad);
	            System.out.println("Depósito exitoso. Saldo actual: $" + cliente.getSaldo());
	        } else {
	            System.out.println("Cliente no encontrado");
	        }
	    }

	    @Override
	    public void retiro(int numCuenta, float cantidad) {
	    	// TODO Auto-generated method stub
	    	
	        if (cantidad <= 0) {
	            System.out.println("El retiro debe ser mayor a $0");
	            return;
	        }
	        Clientes cliente = buscarPorNumCuenta(numCuenta);
	        if (cliente != null) {
	            if (cliente.getSaldo() >= cantidad) {
	                cliente.setSaldo(cliente.getSaldo() - cantidad);
	                System.out.println("Retiro exitoso");
	            } else {
	                System.out.println("Saldo insuficiente para realizar el retiro");
	            }
	            System.out.println("Saldo actual: $" + cliente.getSaldo());
	        } else {
	            System.out.println("Cliente no encontrado");
	        }
	    }

	    @Override
	    public void eliminarCliente(int numCuenta) {
	    	// TODO Auto-generated method stub
	    	
	        Clientes cliente = buscarPorNumCuenta(numCuenta);
	        if (cliente != null) {
	            lista.remove(cliente);
	            System.out.println("Cliente eliminado correctamente");
	        } else {
	            System.out.println("Cliente no encontrado");
	        }
	    }

	    @Override
	    public void editarCliente(int numCuenta, String nuevoNombre, String nuevoCorreo) {
	    	// TODO Auto-generated method stub
	    	
	        Clientes cliente = buscarPorNumCuenta(numCuenta);
	        if (cliente != null) {
	            cliente.setNombre(nuevoNombre);
	            cliente.setCorreo(nuevoCorreo);
	            System.out.println("Cliente editado correctamente");
	        } else {
	            System.out.println("Cliente no encontrado");
	        }
	    }
	

}
