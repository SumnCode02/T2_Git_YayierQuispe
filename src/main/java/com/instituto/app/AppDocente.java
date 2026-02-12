package com.instituto.app;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;
import com.instituto.model.Docente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AppDocente {

	public static void main(String[] args) {

		// 1. INICIALIZAR EL JPA
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("appInstitutoJPA");
		EntityManager em = emf.createEntityManager();

		// Inicializando variables
		Docente objDocente = new Docente();
		Scanner scanner = new Scanner(System.in);

		int opcion = 0;

		// INICIO DEL MENU
		while (opcion != 5) {

			System.out.println("\n--- CRUD DOCENTE ---");
			System.out.println("1. Crear");
			System.out.println("2. Buscar");
			System.out.println("3. Actualizar");
			System.out.println("4. Eliminar");
			System.out.println("5. Salir");
			System.out.print("Elija una opción: ");

			opcion = scanner.nextInt();
			scanner.nextLine();

			switch (opcion) {

			case 1:
				// 2. DATOS
				System.out.print("Digite el nombre: ");
				objDocente.setNombre(scanner.nextLine());

				System.out.print("Digite el sueldo: ");
				objDocente.setSueldo(new BigDecimal(scanner.nextLine()));

				System.out.print("Digite el email: ");
				objDocente.setEmail(scanner.nextLine());

				System.out.print("Digite su fecha de nacimiento: ");
				objDocente.setFechaNacimiento(LocalDate.parse(scanner.nextLine()));

				// 3. EJECUTAR
				em.getTransaction().begin();
				em.persist(objDocente);
				em.getTransaction().commit();

				System.out.println("Se ingresó correctamente!");

				break;

			case 2:
				System.out.print("Digite el ID del docente a buscar: ");
				Docente docenteEncontrado = em.find(Docente.class, scanner.nextInt());

				if (docenteEncontrado != null) {
					System.out.println("Id: " + docenteEncontrado.getId());
					System.out.println("Nombre: " + docenteEncontrado.getNombre());
					System.out.println("Sueldo: " + docenteEncontrado.getSueldo());
					System.out.println("Email: " + docenteEncontrado.getEmail());
					System.out.println("F.N: " + docenteEncontrado.getFechaNacimiento() + " \n");
				} else {
					System.out.println("Error: Docente no encontrado!");
				}

				break;

			case 3:
				// DATOS
				System.out.print("Digite el ID del docente a actualizar: ");
				int id = scanner.nextInt();
				Docente docenteActualizar = em.find(Docente.class, id);
				scanner.nextLine();

				if (docenteActualizar != null) {
					System.out.print("Ingrese el nuevo nombre: ");
					docenteActualizar.setNombre(scanner.nextLine());

					System.out.print("Ingrese el nuevo sueldo: ");
					docenteActualizar.setSueldo(new BigDecimal(scanner.nextLine()));

					System.out.println("Ingrese el nuevo email: ");
					docenteActualizar.setEmail(scanner.nextLine());

					System.out.print("Ingrese la fecha de nacimiento: ");
					docenteActualizar.setFechaNacimiento(LocalDate.parse(scanner.nextLine()));

					// 3. EJECUTAR
					em.getTransaction().begin();
					em.merge(docenteActualizar);
					em.getTransaction().commit();

					System.out.println("Se actualizó correctamente!");
				} else {
					System.out.println("Error: Docente no encontrado!");
				}

				break;

			case 4:
				// 2. DATOS
				System.out.print("Digite el ID: ");

				Docente docenteEliminar = em.find(Docente.class, scanner.nextInt());

				if (docenteEliminar != null) {
					// 3. EJECUTAR
					em.getTransaction().begin();
					em.remove(docenteEliminar);
					em.getTransaction().commit();

					System.out.println("Se eliminó correctamente!");
				} else {
					System.out.println("Error: Docente no encontrado!");
				}

				break;

			case 5:
				System.out.println("Hasta luego!");
				em.close();
				emf.close();
				break;

			default:
				System.out.println("Opción no válida \n");
				break;
			}
		}
		// FIN DEL MENU
	}

}
