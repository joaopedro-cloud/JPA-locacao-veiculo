package sistema.application;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import sistema.entities.Cliente;
import sistema.entities.Locacao;
import sistema.entities.Veiculo;

import java.util.List;
import java.util.Scanner;

public class ProgramLocacao {
    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("SistemaDeLocacaoDeVeiculos");
        EntityManager em = emf.createEntityManager();

        Scanner sc = new Scanner(System.in);

        String jpql = "select u from Veiculo u";
        TypedQuery<Veiculo> query = em.createQuery(jpql, Veiculo.class);
        query.getResultList();

        List<Veiculo> opcoes= query.getResultList();

        System.out.println();

        System.out.println("Qual carro deseja alugar? ");

        System.out.println();

        for (Veiculo carros : opcoes) {
            System.out.println("Modelo do Carro: " + carros.getModeloCarro());
            System.out.println("Código: "+ carros.getCodigoDeChassi());
        }

        System.out.print("Resposta: ");
        String carroEscolha = sc.nextLine();

        System.out.println();

        System.out.println("Data da locação: ");
        double dataLocacao = sc.nextDouble();

        System.out.println("Data de devolução: ");
        double dataDevolucao = sc.nextDouble();

        System.out.println("Valor da locacao: ");
         double valorDaLocacao = sc.nextDouble();

        Locacao locacao = new Locacao(dataLocacao,dataDevolucao,valorDaLocacao);


        Cliente cliente = em.find(Cliente.class, 1L);

        System.out.println();

        System.out.println("Relatório: ");

        System.out.println("Cliente: "+cliente.getNome());
        System.out.println();

        System.out.println("Carro Escolhido: "+ carroEscolha);

        System.out.println("\n Valor total da Locação: "+locacao.calculoValor());
    }
}
