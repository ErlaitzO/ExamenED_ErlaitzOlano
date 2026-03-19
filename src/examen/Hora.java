package examen;

/**
 * @author DAM12
 * @version 1.0
 */

/**
 *  La clase hora valida las variables introducidas y devuelve un booleano dependiendo del resultado.
 */

public class Hora {
	public static boolean horaValida;
	
/**
 * El método validarHora recibe tres valores. Segundos, minutos y horas y calcula que sea una hora lógica y válida.
 * @param segundos Recoge los segundos que se van a introducir en el método.
 * @param minutos Recoge los minutos que se van a introducir en el método.
 * @param horas Recoge las horas que se van a introducir en el método.
 * @return Devuelve un booleano dependiendo si la hora es correcta o incorrecta. Si es correcta un true si es incorrecta un false.
 */

	public static boolean validarHora(int segundos, int minutos, int horas) {
		horaValida = true;
		if ((horas >= 0) && (minutos >= 0) && (segundos >= 0)) {
			if (horas > 23) {
				horaValida = false;
			} else if (minutos > 59) {
				horaValida = false;
			} else if (segundos > 59) {
				horaValida = false;
			}
		} else {
			horaValida = false;
		}
		return horaValida;
	}
}