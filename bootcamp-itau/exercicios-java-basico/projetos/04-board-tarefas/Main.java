import java.sql.*;
import java.util.Scanner;

public class Main {
    static Scanner sc=new Scanner(System.in);
    // Configure as variáveis de ambiente DB_URL, DB_USER e DB_PASSWORD antes de executar.
    static Connection conectar() throws SQLException {
        return DriverManager.getConnection(System.getenv("DB_URL"),System.getenv("DB_USER"),System.getenv("DB_PASSWORD"));
    }
    static void prepararBanco() throws SQLException {
        String sql="CREATE TABLE IF NOT EXISTS boards (id INT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(120) NOT NULL)";
        try(Connection c=conectar();Statement st=c.createStatement()){st.execute(sql);}
        String cols="CREATE TABLE IF NOT EXISTS colunas (id INT AUTO_INCREMENT PRIMARY KEY, board_id INT NOT NULL, nome VARCHAR(100), ordem_coluna INT, tipo VARCHAR(20), FOREIGN KEY(board_id) REFERENCES boards(id) ON DELETE CASCADE)";
        try(Connection c=conectar();Statement st=c.createStatement()){st.execute(cols);}
        String cards="CREATE TABLE IF NOT EXISTS cards (id INT AUTO_INCREMENT PRIMARY KEY, coluna_id INT NOT NULL, titulo VARCHAR(150), descricao TEXT, criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP, bloqueado BOOLEAN DEFAULT FALSE, motivo_bloqueio TEXT, FOREIGN KEY(coluna_id) REFERENCES colunas(id) ON DELETE CASCADE)";
        try(Connection c=conectar();Statement st=c.createStatement()){st.execute(cards);}
    }
    public static void main(String[] args){
        try{prepararBanco();}catch(Exception e){System.out.println("Não foi possível conectar ao MySQL. Configure DB_URL, DB_USER, DB_PASSWORD e o driver JDBC. "+e.getMessage());return;}
        while(true){System.out.println("\n1-Criar board 2-Listar boards 3-Excluir board 0-Sair");int op=ler("Opção: ");try{switch(op){case 1->criar();case 2->listar();case 3->excluir();case 0->{return;}default->System.out.println("Inválido.");}}catch(SQLException e){System.out.println("Erro no banco: "+e.getMessage());}}
    }
    static int ler(String p){System.out.print(p);return Integer.parseInt(sc.nextLine());}
    static void criar() throws SQLException {
        System.out.print("Nome do board: ");String nome=sc.nextLine();
        try(Connection c=conectar();PreparedStatement ps=c.prepareStatement("INSERT INTO boards(nome) VALUES(?)",Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,nome);ps.executeUpdate();ResultSet rs=ps.getGeneratedKeys();rs.next();int id=rs.getInt(1);
            inserirColuna(c,id,"A fazer",1,"INICIAL");inserirColuna(c,id,"Concluído",2,"FINAL");inserirColuna(c,id,"Cancelado",3,"CANCELAMENTO");
            System.out.println("Board criado com ID "+id);
        }
    }
    static void inserirColuna(Connection c,int id,String nome,int ordem,String tipo)throws SQLException{try(PreparedStatement p=c.prepareStatement("INSERT INTO colunas(board_id,nome,ordem_coluna,tipo) VALUES(?,?,?,?)")){p.setInt(1,id);p.setString(2,nome);p.setInt(3,ordem);p.setString(4,tipo);p.executeUpdate();}}
    static void listar()throws SQLException{try(Connection c=conectar();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT id,nome FROM boards ORDER BY id")){while(r.next())System.out.println(r.getInt(1)+" - "+r.getString(2));}}
    static void excluir()throws SQLException{int id=ler("ID do board: ");try(Connection c=conectar();PreparedStatement p=c.prepareStatement("DELETE FROM boards WHERE id=?")){p.setInt(1,id);System.out.println(p.executeUpdate()>0?"Board excluído.":"Board não encontrado.");}}
}
