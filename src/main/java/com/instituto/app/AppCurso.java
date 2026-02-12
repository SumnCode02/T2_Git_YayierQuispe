package com.instituto.app;

import java.util.Scanner;
import com.instituto.model.Curso;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AppCurso {

	public static void main(String[] args) {

		// 1. INICIALIZAR EL JPA
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("appInstitutoJPA");
		EntityManager em = emf.createEntityManager();

		// Inicializando variables
		Curso objCurso = new Curso();
		Scanner scanner = new Scanner(System.in);

		int opcion = 0;

		// INICIO DEL MENU
		while (opcion != 5) {

			System.out.println("\n--- CRUD CURSO ---");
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
				System.out.print("Digite el nombre del curso: ");
				objCurso.setNombre(scanner.nextLine());

				System.out.print("Digite el código del curso: ");
				objCurso.setCodigo(scanner.nextLine());

				System.out.print("Digite los créditos: ");
				objCurso.setCreditos(scanner.nextInt());
				scanner.nextLine();

				System.out.print("Digite las horas semanales: ");
				objCurso.setHorasSemanales(scanner.nextInt());
				scanner.nextLine();

				// 3. EJECUTAR
				em.getTransaction().begin();
				em.persist(objCurso);
				em.getTransaction().commit();

				System.out.println("Se ingresó correctamente!");

				break;

			case 2:
				System.out.print("Digite el ID del curso a buscar: ");
				Curso cursoEncontrado = em.find(Curso.class, scanner.nextInt());

				if (cursoEncontrado != null) {
					System.out.println("Id: " + cursoEncontrado.getId());
					System.out.println("Nombre: " + cursoEncontrado.getNombre());
					System.out.println("Código: " + cursoEncontrado.getCodigo());
					System.out.println("Créditos: " + cursoEncontrado.getCreditos());
					System.out.println("Horas Semanales: " + cursoEncontrado.getHorasSemanales() + " \n");
				} else {
					System.out.println("Error: Curso no encontrado!");
				}

				break;

			case 3:
				// DATOS
				System.out.print("Digite el ID del curso a actualizar: ");
				int id = scanner.nextInt();
				Curso cursoActualizar = em.find(Curso.class, id);
				scanner.nextLine();

				if (cursoActualizar != null) {
					System.out.print("Ingrese el nuevo nombre: ");
					cursoActualizar.setNombre(scanner.nextLine());

					System.out.print("Ingrese el nuevo código: ");
					cursoActualizar.setCodigo(scanner.nextLine());

					System.out.print("Ingrese los créditos: ");
					cursoActualizar.setCreditos(scanner.nextInt());
					scanner.nextLine();

					System.out.print("Ingrese las horas semanales: ");
					cursoActualizar.setHorasSemanales(scanner.nextInt());
					scanner.nextLine();

					// 3. EJECUTAR
					em.getTransaction().begin();
					em.merge(cursoActualizar); 
					em.getTransaction().commit();

					System.out.println("Se actualizó correctamente!");
				} else {
					System.out.println("Error: Curso no encontrado!");
				}

				break;

			case 4:
				// 2. DATOS
				System.out.print("Digite el ID: ");

				Curso cursoEliminar = em.find(Curso.class, scanner.nextInt());

				if (cursoEliminar != null) {
					// 3. EJECUTAR
					em.getTransaction().begin();
					em.remove(cursoEliminar);
					em.getTransaction().commit();

					System.out.println("Se eliminó correctamente!");
				} else {
					System.out.println("Error: Curso no encontrado!");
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
