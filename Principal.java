import java.time.LocalDateTime;

public class Principal{
	public static void main(String[] args){
		System.out.println("Hola Mundo");
		mostrarFechaHora();
	}

	public static void mostrarFechaHora(){
		LocalDateTime hora = LocalDateTime.now();
		System.out.println("Fecha y hora actual" + hora);
	}
}
