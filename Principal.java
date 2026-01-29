import java.time.LocalDateTime;

public class Principal{
	public static Scanner teclado = new Scanner(System.in);
	public static void main(String[] args){
		System.out.println("Hola Mundo");
		mostrarFechaHora();
		
		System.out.println("Introduce el número de usuarios a registrar");
		int numero = Integer.parseInt(teclado.nextLine());
		Usuario[] usuarios = crearArray(numero);
		
		for(int i = 0; i < numero; i++){
			System.out.println("NOMBRE: " + usuarios[i].getNombre);
			System.out.println("APELLIDOS: " + usuarios[i].getApellidos);
			System.out.println("EMAIL: " + usuarios[i].getEmail);
		}
	}

	public static void mostrarFechaHora(){
		LocalDateTime hora = LocalDateTime.now();
		System.out.println("Fecha y hora actual" + hora);
	}

	public static Usuario[] crearArray(int numero){
		Usuario[] usuarios = new Usuario[numero];
		
		for(int i = 0; i < numero; i++){
			System.out.println((i+1) + "USUARIO");
			
			System.out.println("Introduce el nombre: ");
			String nombre = teclado.nextLine();
			System.out.println("Introduce los apellidos");
			String apellidos = teclado.nextLine();
			System.out.println("Introduce el email");
			String email = teclado.nextLine();

			usuarios[i]  = new Usuario(nombre, apellidos, email);
			 
		}
		return usuarios;
	}
}
