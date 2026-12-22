//package psp_2024.procesos.EJEMPLOS_LIBRO_TEXTO;

import java.io.*;

/*
 * Ejemplo básico de ejecución de comandos del sistema operativo
 * Windows como procesos hijos del main java, y lectura y presentación
 * en pantalla de la salida de dichos comandos. Se incluye además de
 * la salida estándar, el tratamiento de la salida de error.
 */

public class Ejemplo2 {
	public static void main(String[] args) throws IOException {

		Process p1 = new ProcessBuilder("CMD", "/C", "PInGs", "8.8.8.8").start();
		Process p2 = new ProcessBuilder("CMD", "/C", "tasklist").start();
		//Process p = new ProcessBuilder("CMD", "/C", "tasklist").start();
		//Process p = new ProcessBuilder("CMD", "/C", "cmd /C tasklist | find \"notepad\"").start();
		//Process p = new ProcessBuilder("CMD", "/C", "dir c:\\users").start();
		
		
		leerProceso(p1);
		leerProceso(p2);				
		
	}

	private static void leerProceso(Process p)  {
		try {

			InputStream is = p.getInputStream();

			// mostramos en pantalla caracter a caracter
			int c;
			while ((c = is.read()) != -1)
				System.out.print((char) c);
			
			is.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

		// COMPROBACION DE ERROR - 0 bien - 1 mal
		int exitVal;
		try {
			exitVal = p.waitFor();
			System.out.println("Valor de Salida: " + exitVal);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		InputStream is = p.getErrorStream();
		InputStreamReader isr = new InputStreamReader(is);
		BufferedReader br = new BufferedReader(isr);
		
		String linea = null;
		
		while ((linea = br.readLine()) != null) {
			System.out.println(linea);
		
		
		}

	}

}// Ejemplo2
