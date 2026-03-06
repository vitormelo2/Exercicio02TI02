import java.sql.*;
import java.util.*;

public class ProdutoDAO {

    public void inserir(Produto p){
        try{
            Connection c=Conexao.conectar();
            PreparedStatement st=c.prepareStatement("insert into produto(nome,preco) values(?,?)");
            st.setString(1,p.getNome());
            st.setDouble(2,p.getPreco());
            st.execute();
            c.close();
        }catch(Exception e){e.printStackTrace();}
    }

    public List<Produto> listar(){
        List<Produto> lista=new ArrayList<>();
        try{
            Connection c=Conexao.conectar();
            Statement st=c.createStatement();
            ResultSet rs=st.executeQuery("select * from produto");
            while(rs.next()){
                Produto p=new Produto(rs.getInt("id"),rs.getString("nome"),rs.getDouble("preco"));
                lista.add(p);
            }
            c.close();
        }catch(Exception e){e.printStackTrace();}
        return lista;
    }

    public void atualizar(Produto p){
        try{
            Connection c=Conexao.conectar();
            PreparedStatement st=c.prepareStatement("update produto set nome=?,preco=? where id=?");
            st.setString(1,p.getNome());
            st.setDouble(2,p.getPreco());
            st.setInt(3,p.getId());
            st.execute();
            c.close();
        }catch(Exception e){e.printStackTrace();}
    }

    public void excluir(int id){
        try{
            Connection c=Conexao.conectar();
            PreparedStatement st=c.prepareStatement("delete from produto where id=?");
            st.setInt(1,id);
            st.execute();
            c.close();
        }catch(Exception e){e.printStackTrace();}
    }
}