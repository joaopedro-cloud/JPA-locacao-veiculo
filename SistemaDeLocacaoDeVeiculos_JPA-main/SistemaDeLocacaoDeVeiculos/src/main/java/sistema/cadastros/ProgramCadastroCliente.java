package sistema.cadastros;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sistema.entities.Cliente;


import java.io.IOException;
import java.util.Scanner;

public class ProgramCadastroCliente {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Data de Nascimento: ");
        String dataDeNascimento = sc.nextLine();

        Cliente cliente = new Cliente(nome, cpf, dataDeNascimento);

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("SistemaDeLocacaoDeVeiculos");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(cliente);
        em.getTransaction().commit();

        sc.close();
        em.close();
        emf.close();


    }
}
