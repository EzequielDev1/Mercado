package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectionFactory.ConnectionDatabase;
import model.Venda;
import model.VendaProduto;

public class VendaProdutoDAO {
	
	
	public void create(VendaProduto vendaProduto) {
		Connection con = ConnectionDatabase.getConnection();
		PreparedStatement stmt = null;
		try {
			stmt = con.prepareStatement("INSERT INTO VendaProduto values(?, ?, ?, ?, ?)");
			stmt.setString(1, vendaProduto.getIdVenda());
			stmt.setString(2, vendaProduto.getIdProduto());
			stmt.setString(3, vendaProduto.getPrecoUn());
			stmt.setString(4, vendaProduto.getQuantidade());
			stmt.setString(5, vendaProduto.getPrecoTotal());

			stmt.execute();
			System.out.println("VendaProduto cadastrada!");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Erro ao cadastrar!", e);
		} finally {
			ConnectionDatabase.closeConnection(con, stmt);
		}

	}
	
	
	public ArrayList<VendaProduto> read() {
		Connection con = ConnectionDatabase.getConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<VendaProduto> vendaProdutos = new ArrayList<>();
		try {
			stmt = con.prepareStatement("SELECT * FROM VendaProduto");
			rs = stmt.executeQuery();
			while(rs.next()) {
				VendaProduto vendaProduto = new VendaProduto();
				vendaProduto.setIdVenda(rs.getString("idVenda"));
				vendaProduto.setIdProduto(rs.getString("idProduto"));
				vendaProduto.setPrecoUn(rs.getString("precoUn"));
				vendaProduto.setQuantidade(rs.getString("quantidade"));
				vendaProduto.setPrecoTotal(rs.getString("precoTotal"));

				vendaProdutos.add(vendaProduto);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Erro ao ler informações!", e);
		} finally {
			ConnectionDatabase.closeConnection(con, stmt, rs);
		}		
		return vendaProdutos;
	}

	public void update(VendaProduto vendaProduto) {
		Connection con = ConnectionDatabase.getConnection();
		PreparedStatement stmt = null;
		try {
			stmt = con.prepareStatement("update VendaProduto set idVenda = ?, idProduto = ?, precoUn = ?,"
					+ " quantidade = ?, precoTotal = ?"
					+ "where idVendaProduto = ?");
			stmt.setString(1, vendaProduto.getIdVenda());
			stmt.setString(2, vendaProduto.getIdProduto());
			stmt.setString(3, vendaProduto.getPrecoUn());
			stmt.setString(4, vendaProduto.getQuantidade());
			stmt.setString(5, vendaProduto.getPrecoTotal());
			stmt.setString(6, vendaProduto.getIdVendaProduto());

			stmt.executeUpdate();
			System.out.println("VendaProduto atualizada!");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Erro ao atualizar!", e);
		} finally {
			ConnectionDatabase.closeConnection(con, stmt);
		}

	}
	
	public void delete(String idVendaProduto) {
		Connection con = ConnectionDatabase.getConnection();
		PreparedStatement stmt = null;

		try {
			stmt = con.prepareStatement("DELETE FROM VendaProduto where idVendaProduto = ?");
			stmt.setString(1, idVendaProduto);

			stmt.execute();
			System.out.println("VendaProduto excluida!");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw new RuntimeException("Erro ao excluir!", e);
		}finally {
			ConnectionDatabase.closeConnection(con, stmt);
		}	
	}
	
	public ArrayList<VendaProduto> search(String pesquisa) {
		Connection con = ConnectionDatabase.getConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<VendaProduto> vendaProdutos = new ArrayList<>();
		try {
			stmt = con.prepareStatement("SELECT * FROM VendaProduto where idVendaProduto = ? or idVenda = ? "
					+ " or idProduto = ?");
			stmt.setString(1,"%"+pesquisa+"%");
			stmt.setString(2,"%"+pesquisa+"%");
			stmt.setString(3,"%"+pesquisa+"%");
			rs = stmt.executeQuery();
			while(rs.next()) {
				VendaProduto vendaProduto = new VendaProduto();
				vendaProduto.setIdVenda(rs.getString("idVenda"));
				vendaProduto.setIdProduto(rs.getString("idProduto"));
				vendaProduto.setPrecoUn(rs.getString("precoUn"));
				vendaProduto.setQuantidade(rs.getString("quantidade"));
				vendaProduto.setPrecoTotal(rs.getString("precoTotal"));
				vendaProdutos.add(vendaProduto);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Erro ao buscar informações!", e);
		} finally {
			ConnectionDatabase.closeConnection(con, stmt, rs);
		}		
		return vendaProdutos;
	}
	
}
