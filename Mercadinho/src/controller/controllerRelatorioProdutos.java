package controller;

import java.io.IOException;
import java.net.URL;
import java.util.Observable;
import java.util.Optional;
import java.util.ResourceBundle;

import application.Main;
import dao.ClienteDAO;
import dao.ProdutoDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import model.Cliente;
import model.Produto;

public class controllerRelatorioProdutos implements Initializable{

	@FXML
	private Button btCadastrar;

	@FXML
	private Button btCliente;

	@FXML
	private Button btEditar;

	@FXML
	private Button btExcluir;

	@FXML
	private Button btFuncionario;

	@FXML
	private Button btHome;

	@FXML
	private Button btPesquisar;

	@FXML
	private Button btProduto;

	@FXML
	private Button btRegistrarVenda;

	@FXML
	private Button btSair;

	@FXML
	private Button btVenda;

	@FXML
	private TableColumn<Produto, String> columnCodBarra;

	@FXML
	private TableColumn<Produto, String> columnDataFab;

	@FXML
	private TableColumn<Produto, String> columnDataVal;

	@FXML
	private TableColumn<Produto, String> columnEstoque;

	@FXML
	private TableColumn<Produto, String> columnIndice;

	@FXML
	private TableColumn<Produto, String> columnNome;

	@FXML
	private TableColumn<Produto, String> columnPrecoUn;

	@FXML
	private TableColumn<Produto, String> columnTipoUn;

	@FXML
	private TableView<Produto> tableProdutos;

	@FXML
	private TextField txtPesquisar;

	@FXML
	private Text txtUser;

	public static Produto produtoEditar = new Produto();
	@FXML
	void actionCadastrar(ActionEvent event) throws IOException {
		produtoEditar = null;
		Main.TelaCadastroProd();
		carregarTableProduto();
	}

	@FXML
	void actionCliente(ActionEvent event) throws IOException {
		Main.TelaCliente();
	}

	@FXML
	void actionEditar(ActionEvent event) throws IOException {
		int linha = tableProdutos.getSelectionModel().getSelectedIndex();

		if(linha == -1) {
			Alert aviso = new Alert(AlertType.ERROR);
			aviso.setTitle("Erro!");
			aviso.setContentText("Selecione um produto primeiro para editar!");
			aviso.show();
		}else {
			produtoEditar = tableProdutos.getItems().get(linha);
			Main.TelaCadastroProd();
		}
		carregarTableProduto();
	}

	@FXML
	void actionExcluir(ActionEvent event) {
		int linha = tableProdutos.getSelectionModel().getSelectedIndex();

		if(linha == -1) {
			Alert aviso = new Alert(AlertType.ERROR);
			aviso.setTitle("Erro ao apagar!");
			aviso.setContentText("Selecione um produto primeiro!");
			aviso.show();
		}else {
			Produto produto = new Produto();
			ProdutoDAO prodDAO = new ProdutoDAO();
			produto = tableProdutos.getItems().get(linha);

			Alert msg = new Alert(AlertType.CONFIRMATION);
			msg.setTitle("Excluir Produto");
			msg.setHeaderText("Excluir");
			msg.setContentText("Deseja realmente excluir o produto "+produto.getNomeProduto()+"?");

			Optional<ButtonType> confirmacao = msg.showAndWait();
			if(confirmacao.isPresent() && confirmacao.get() == ButtonType.OK) {
				prodDAO.delete(produto.getCodBarra());
				Alert aviso = new Alert(AlertType.INFORMATION);
				aviso.setTitle("Produto apagado!");
				aviso.setContentText("O produto foi apagado com sucesso!");
				aviso.show();
				carregarTableProduto();
			} 		
		}
	}

	@FXML
	void actionFuncionario(ActionEvent event) {

	}

	@FXML
	void actionHome(ActionEvent event) throws IOException {
		Main.TelaHome();
	}

	@FXML
	void actionPesquisar(ActionEvent event) {
		if(txtPesquisar.getText().equals("")) {
			carregarTableProduto();
		}else {
			pesquisarTableProduto();
		}
	}

	@FXML
	void actionProduto(ActionEvent event) {

	}

	@FXML
	void actionRegistrarVenda(ActionEvent event) throws IOException {
		Main.TelaRegistrarVenda();
	}

	@FXML
	void actionSair(ActionEvent event) throws IOException {
		Alert msg = new Alert(AlertType.CONFIRMATION);
		msg.setHeaderText("Sair do Sistema");
		msg.setContentText("SAIR");
		msg.setTitle("Deseja sair do sistema? ");

		Optional<ButtonType> sair = msg.showAndWait();
		if(sair.isPresent() && sair.get() == ButtonType.OK) {
			Main.TelaLogin();
		} 	
	}

	@FXML
	void actionVenda(ActionEvent event) throws IOException {
		Main.TelaRelatorioVenda();
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		txtUser.setText(controllerLogin.funcionario.getNomeFuncionario());
		carregarTableProduto();
	}

	private ObservableList<Produto> arrayProdutos;
	public void carregarTableProduto() {
		ProdutoDAO prodDAO = new ProdutoDAO();
		arrayProdutos = FXCollections.observableArrayList(prodDAO.read());

		columnIndice.setCellValueFactory(new PropertyValueFactory<>("idProduto"));
		columnNome.setCellValueFactory(new PropertyValueFactory<>("nomeProduto"));
		columnCodBarra.setCellValueFactory(new PropertyValueFactory<>("codBarra"));
		columnTipoUn.setCellValueFactory(new PropertyValueFactory<>("tipoUn"));
		columnPrecoUn.setCellValueFactory(new PropertyValueFactory<>("precoUn"));
		columnEstoque.setCellValueFactory(new PropertyValueFactory<>("estoque"));
		columnDataFab.setCellValueFactory(new PropertyValueFactory<>("dataFab"));
		columnDataVal.setCellValueFactory(new PropertyValueFactory<>("dataVal"));

		tableProdutos.setItems(arrayProdutos);
	}

	public void pesquisarTableProduto() {
		ProdutoDAO prodDAO = new ProdutoDAO();
		arrayProdutos = FXCollections.observableArrayList(prodDAO.search(txtPesquisar.getText()));

		columnIndice.setCellValueFactory(new PropertyValueFactory<>("idProduto"));
		columnNome.setCellValueFactory(new PropertyValueFactory<>("nomeProduto"));
		columnCodBarra.setCellValueFactory(new PropertyValueFactory<>("codBarra"));
		columnTipoUn.setCellValueFactory(new PropertyValueFactory<>("tipoUn"));
		columnPrecoUn.setCellValueFactory(new PropertyValueFactory<>("precoUn"));
		columnEstoque.setCellValueFactory(new PropertyValueFactory<>("estoque"));
		columnDataFab.setCellValueFactory(new PropertyValueFactory<>("dataFab"));
		columnDataVal.setCellValueFactory(new PropertyValueFactory<>("dataVal"));

		tableProdutos.setItems(arrayProdutos);
	}





}
