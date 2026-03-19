package actividad4;

public class Main {
	public static void main(String[] args) {
		Cliente cliente1 = new Cliente(49123116, "Julieta", "Condori");
		
		//contacto
		cliente1.setTelefono(1152293294);
		cliente1.setMail("49123116@fatimarem.edu.ar");
		cliente1.setDireccion("Martinez Castro y Ordoñez");
		cliente1.setLocalidad("Villa Soldati");
		cliente1.setCodigoPostal(1437);
		
		//seguridad
		cliente1.setClaveSeguridad(2718231);
		
		//categoria
		cliente1.setClaseCliente('A');
		
		//tarjeta
		cliente1.setTipoTarjeta("VISA");
		cliente1.setNumeroTarjeta(213342313);
		
		//billetera
		cliente1.setTipoBilletera("Gold");
		cliente1.setDeudaTarjeta(15000);
		cliente1.setSaldoEnCuenta(80000);
		
		cliente1.cobroMantenimiento();		
		cliente1.interesAhorros();		
		
		System.out.println("Cierre de mes");
		cliente1.cierreMes();
		
		System.out.println("Resumen: "+cliente1.mostrarResumen());
	}
}
