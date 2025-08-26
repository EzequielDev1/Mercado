package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import connectionFactory.ConnectionDatabase;
import model.RelatorioVenda;

public class RelatorioVendaDAO {
	
	
	public ArrayList<RelatorioVenda> read() {
		Connection con = ConnectionDatabase.getConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		ArrayList<RelatorioVenda> relatorioVendas = new ArrayList<>();
		try {
			stmt = con.prepareStatement("SELECT * FROM VW_RelatorioVendas");
			rs = stmt.executeQuery();
			int i =1; 
			while(rs.next()) {
				RelatorioVenda relatorioVenda = new RelatorioVenda();
				relatorioVenda.setIdVenda(""+i);
				relatorioVenda.setIdProduto(rs.getString("nomeProduto"));
				relatorioVenda.setIdFuncionario(rs.getString("nomeFuncionario"));
				relatorioVenda.setIdCliente(rs.getString("nomeCliente"));
				relatorioVenda.setPrecoUn(rs.getString("precoUn"));
				relatorioVenda.setQuantidade(rs.getString("quantidade"));
				relatorioVenda.setPrecoTotal(rs.getString("precoTotal"));
				relatorioVenda.setDataVenda(rs.getString("dataVenda"));
				relatorioVendas.add(relatorioVenda);
				i++;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Erro ao ler informações!", e);
		} finally {
			ConnectionDatabase.closeConnection(con, stmt, rs);
		}		
		return relatorioVendas;
	}
	
	
	public ArrayList<RelatorioVenda> search(String pesquisa) {
		Connection con = ConnectionDatabase.getConnection();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		pesquisa = "%" + pesquisa + "%";
		ArrayList<RelatorioVenda> relatorioVendas = new ArrayList<>();
		try {
			stmt = con.prepareStatement("SELECT * FROM VW_RelatorioVendas where nomeFuncionario like ?"
					+ " or nomeCliente like ?");
			stmt.setString(1, pesquisa);
			stmt.setString(2, pesquisa);
			rs = stmt.executeQuery();
			int i =1; 
			while(rs.next()) {
				RelatorioVenda relatorioVenda = new RelatorioVenda();
				relatorioVenda.setIdVenda(""+i);
				relatorioVenda.setIdProduto(rs.getString("nomeProduto"));
				relatorioVenda.setIdFuncionario(rs.getString("nomeFuncionario"));
				relatorioVenda.setIdCliente(rs.getString("nomeCliente"));
				relatorioVenda.setPrecoUn(rs.getString("precoUn"));
				relatorioVenda.setQuantidade(rs.getString("quantidade"));
				relatorioVenda.setPrecoTotal(rs.getString("precoTotal"));
				relatorioVenda.setDataVenda(rs.getString("dataVenda"));
				relatorioVendas.add(relatorioVenda);
				i++;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Erro ao ler informações!", e);
		} finally {
			ConnectionDatabase.closeConnection(con, stmt, rs);
		}		
		return relatorioVendas;
	}

}
