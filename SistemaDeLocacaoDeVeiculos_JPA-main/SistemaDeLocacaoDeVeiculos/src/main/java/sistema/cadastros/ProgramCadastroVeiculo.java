package sistema.cadastros;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sistema.entities.Veiculo;


import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class ProgramCadastroVeiculo {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.print("Modelo: ");
        String modeloCarro = sc.nextLine();

        System.out.print("Código do Chassi: ");
        String codigoDeChassi = sc.nextLine();

        System.out.print("Valor: ");
        Double valorDaLocacao = sc.nextDouble();

        Veiculo veiculo = new Veiculo(modeloCarro, codigoDeChassi, valorDaLocacao);

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("SistemaDeLocacaoDeVeiculos");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(veiculo);
        em.getTransaction().commit();

        sc.close();
        em.close();
        emf.close();

    }
}
