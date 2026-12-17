package GrupoUranzuV2;

import java.util.Scanner;

public class GrupoUranzuV2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Variables de inicio de sesión
        String userReg = "";
        String passReg = "";


        boolean logueado = false;
        String[] usuario= {"Damian", "Iker", "Oier"};
        String[] password= {"Dami12", "Iker12", "Oier12"};
        
        System.out.println("BIENVENIDO A TRANSPORTES URANZU");

        int opcion;

        do {

            System.out.println();
            System.out.println("--- MENÚ PRINCIPAL ---");
            System.out.println("1.- Registrarse");
            System.out.println("2.- Iniciar Sesión");
            System.out.println("3.- Info de la empresa");

            if (logueado) {
                System.out.println("4.- Cotizar transporte");
            }

            System.out.println("5.- Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("Nuevo usuario:");
                    userReg = sc.nextLine();

                    System.out.println("Nueva contraseña:");
                    passReg = sc.nextLine();


                    System.out.println("Usuario guardado.");

                    break;

                case 2:

                    

                        if (!logueado) {

                            System.out.println("Usuario:");
                            String userIn = sc.nextLine();

                            System.out.println("Contraseña:");
                            String passIn = sc.nextLine();
                            for(int i=0; i<usuario.length; i++) {
                            	
                           
	                            if (userIn.equals(userReg) && passIn.equals(passReg)) {
	
	                                logueado = true;
	
	                               
	
	                            } else if (userIn.equals(usuario[i]) && passIn.equals(password[i])) {
	
	                            	logueado = true;
	                            	
	
	                            }
                            }
                        } else {

                            System.out.println("Ya tienes la sesión iniciada.");

                        }
                        if (logueado) {
                        	System.out.println("Sesion Iniciada");
                        } else {
                        	System.out.println("Datos incorrectos.");
                        }
                    

                    break;

                case 3:
                	String [] info= {"Transportes Uranzu.", "Llevamos minerales, alimentos y materiales.", "Inicia sesión para poder cotizar tu envío."};
                    for(String elem:info) {
                    	System.out.println(elem);
                    }

                    break;

                case 4:

                    if (logueado) {

                        int respuesta;

                        // Variables para realizar la cotización
                        boolean tieneTipo = false;
                        boolean tieneCantidad = false;

                        String mercancia = "";
                        double cantidad = 0;
                        double precio = 0;

                        do {

                            System.out.println();
                            System.out.println("--- COTIZAR ---");
                            System.out.println("1.- Elegir mercancía");
                            System.out.println("2.- Cantidad");
                            System.out.println("3.- Origen, destino y resumen");
                            System.out.println("4.- Volver al menú principal");
                            System.out.print("Elige una opción: ");

                            respuesta = sc.nextInt();
                            sc.nextLine();

                            switch (respuesta) {

                                case 1:
                                	String [] tipoMerc= {"Minerales, ", "Alimentos, ", "Materiales"};
                                	int i=0;
                                    for (String elem:tipoMerc) {
                                    	
                                    	i++;
                                    	System.out.print(i+":"+elem);
                                    }
                                    int tipo = sc.nextInt();

                                    while (tipo < 1 || tipo > 3) {

                                        System.out.println("Error. Elige 1, 2 o 3:");
                                        tipo = sc.nextInt();

                                    }

                                    sc.nextLine();

                                    switch (tipo) {

                                        case 1:

                                            precio = 6;

                                            break;

                                        case 2:

                                            precio = 5;

                                            break;

                                        case 3:

                                            precio = 4.5;

                                            break;

                                    }

                                    tieneTipo = true;

                                    mercancia=tipoMerc[tipo-1];
                                    
                                    System.out.println("Elegido: " + mercancia);

                                    break;

                                case 2:

                                    System.out.println("Cantidad (kg):");

                                    cantidad = sc.nextDouble();

                                    while (cantidad <= 0) {

                                        System.out.println("Pon más de 0:");
                                        cantidad = sc.nextDouble();

                                    }

                                    sc.nextLine();

                                    tieneCantidad = true;

                                    System.out.println("Son " + cantidad + " kg");

                                    break;

                                case 3:

                                    if (tieneTipo && tieneCantidad) {

                                        System.out.println("Origen:");
                                        String origen = sc.nextLine();

                                        System.out.println("Destino:");
                                        String destino = sc.nextLine();

                                        double precioTotal = cantidad * precio;

                                        System.out.println();
                                        System.out.println("RESUMEN");
                                        System.out.println("Llevamos: " + mercancia + " (" + cantidad + " kg)");
                                        System.out.println("De " + origen + " a " + destino);
                                        System.out.println("Total: " + precioTotal + " euros");

                                        tieneTipo = false;
                                        tieneCantidad = false;

                                    } else {

                                        System.out.println("Falta el paso 1 o 2.");

                                    }

                                    break;

                                case 4:

                                    break;

                                default:

                                    System.out.println("Opción incorrecta.");

                                    break;

                            }

                        } while (respuesta != 4);

                    } else {

                        System.out.println("Primero tienes que iniciar sesión.");

                    }

                    break;

                case 5:

                    System.out.println("¡Hasta pronto!");

                    break;

                default:

                    System.out.println("Elige una opción válida.");

                    break;

            }

        } while (opcion != 5);

        sc.close();

    }

}