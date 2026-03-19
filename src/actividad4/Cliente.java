package actividad4;

public class Cliente {
	int dni;
	String nombre;
	String apellido;

	int telefono;
	String mail;
	String direccion;
	String localidad;
	int codigoPostal;

	int claveSeguridad;

	char claseCliente;

	String tipoTarjeta;
	int numeroTarjeta;

	int saldoEnCuenta;
	int deudaTarjeta;

	public Cliente() {

	}

	public Cliente(int dni, String nombre, String apellido) {
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
	}

	public int getDni() {
		return dni;
	}

	public void setDni(int dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getTelefono() {
		return telefono;
	}

	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public int getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(int codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public int getClaveSeguridad() {
		return claveSeguridad;
	}

	public void setClaveSeguridad(int claveSeguridad) {
		this.claveSeguridad = claveSeguridad;
	}

	public char getClaseCliente() {
		return claseCliente;
	}

	public void setClaseCliente(char claseCliente) {
		this.claseCliente = claseCliente;
	}

	public String getTipoTarjeta() {
		return tipoTarjeta;
	}

	public void setTipoTarjeta(String tipoTarjeta) {
		this.tipoTarjeta = tipoTarjeta;
	}

	public int getNumeroTarjeta() {
		return numeroTarjeta;
	}

	public void setNumeroTarjeta(int numeroTarjeta) {
		this.numeroTarjeta = numeroTarjeta;
	}

	public int getSaldoEnCuenta() {
		return saldoEnCuenta;
	}

	public void setSaldoEnCuenta(int saldoEnCuenta) {
		this.saldoEnCuenta = saldoEnCuenta;
	}

	public int getDeudaTarjeta() {
		if() {
		deudaTarjeta=+5000;
		}
		
		return deudaTarjeta;
	}

	public void setDeudaTarjeta(int deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;
	}

}
