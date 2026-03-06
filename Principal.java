import java.util.*;

public class Principal {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ProdutoDAO dao=new ProdutoDAO();
        int op=0;

        while(op!=5){
            System.out.println("1 Listar");
            System.out.println("2 Inserir");
            System.out.println("3 Atualizar");
            System.out.println("4 Excluir");
            System.out.println("5 Sair");
            op=sc.nextInt();

            if(op==1){
                for(Produto p:dao.listar()){
                    System.out.println(p.getId()+" "+p.getNome()+" "+p.getPreco());
                }
            }

            if(op==2){
                sc.nextLine();
                System.out.println("Nome:");
                String nome=sc.nextLine();
                System.out.println("Preco:");
                double preco=sc.nextDouble();
                dao.inserir(new Produto(0,nome,preco));
            }

            if(op==3){
                System.out.println("Id:");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Nome:");
                String nome=sc.nextLine();
                System.out.println("Preco:");
                double preco=sc.nextDouble();
                dao.atualizar(new Produto(id,nome,preco));
            }

            if(op==4){
                System.out.println("Id:");
                int id=sc.nextInt();
                dao.excluir(id);
            }
        }
    }
}