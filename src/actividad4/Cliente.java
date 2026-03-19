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
	
	String tipoBilletera;
	float saldoEnCuenta=0;
	int deudaTarjeta=0;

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
	
	public String getTipoBilletera() {
		return tipoBilletera;
	}

	public void setTipoBilletera(String tipoBilletera) {
		this.tipoBilletera = tipoBilletera;
	}
	public float getSaldoEnCuenta() {
		return saldoEnCuenta;
	}

	public void setSaldoEnCuenta(float saldoEnCuenta) {
		this.saldoEnCuenta = saldoEnCuenta;
	}

	public int getDeudaTarjeta() {
		return deudaTarjeta;
	}

	public void setDeudaTarjeta(int deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;
	}
	
	public void cobroMantenimiento() {
		deudaTarjeta = +5000;
	}

	public void interesAhorros() {
		saldoEnCuenta= saldoEnCuenta*1.10f;		
	}
	
	public void cierreMes() {
		saldoEnCuenta=-deudaTarjeta;
		System.out.println("Saldo en la cuenta: "+saldoEnCuenta);
	}

	public String mostrarResumen() {
		return "Cliente [dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono
				+ ", mail=" + mail + ", direccion=" + direccion + ", localidad=" + localidad + ", codigoPostal="
				+ codigoPostal + ", claveSeguridad=" + claveSeguridad + ", claseCliente=" + claseCliente
				+ ", tipoTarjeta=" + tipoTarjeta + ", numeroTarjeta=" + numeroTarjeta + ", tipoBilletera="
				+ tipoBilletera + ", saldoEnCuenta=" + saldoEnCuenta + ", deudaTarjeta=" + deudaTarjeta + "]";
	}




}
