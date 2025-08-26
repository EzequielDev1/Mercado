package controller;

import java.io.IOException;
import java.lang.classfile.ClassFile.Option;
import java.net.URL;
import java.util.Observable;
import java.util.Optional;
import java.util.ResourceBundle;

import application.Main;
import dao.FuncionarioDAO;
import dao.ProdutoDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import model.Produto;

public class controllerMainMenu implements Initializable{

	@FXML
	private Button btCliente;

	@FXML
	private Button btFuncionario;

	@FXML
	private Button btHome;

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
	private TableColumn<Produto, String> columnCodBarra2;

	@FXML
	private TableColumn<Produto, String> columnDataVal;

	@FXML
	private TableColumn<Produto, String> columnEstoque;

	@FXML
	private TableColumn<Produto, String> columnTipoUn2;

	@FXML
	private TableColumn<Produto, String> columnId;

	@FXML
	private TableColumn<Produto, String> columnIndice;

	@FXML
	private TableColumn<Produto, String> columnNome;

	@FXML
	private TableColumn<Produto, String> columnNome2;

	@FXML
	private TableColumn<Produto, String> columnTipoUn;

	@FXML
	private TableView<Produto> tableProdEB;

	@FXML
	private TableView<Produto> tableProdPV;

	@FXML
	private Text txtTotalVenda;

	@FXML
	private Text txtUser;

	@FXML
	void actionCliente(ActionEvent event) throws IOException {
		Main.TelaCliente();
	}

	@FXML
	void actionFuncionario(ActionEvent event) {

	}

	@FXML
	void actionHome(ActionEvent event) {
		
	}

	@FXML
	void actionProduto(ActionEvent event) throws IOException {
		Main.TelaProduto();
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
		carregarTableProdAV();
		carregarTableProdEB();
		
		FuncionarioDAO funcDAO = new FuncionarioDAO();
		String totalVendido = funcDAO.readTotalVendido(controllerLogin.funcionario.getCpfFuncionario());
		if(totalVendido == null) {
			txtTotalVenda.setText("R$ 0,00");
		}else {
			
			double totalVenda = Double.parseDouble(totalVendido);
			txtTotalVenda.setText("R$ "+String.format("%.2f", totalVenda));
			
		}
		
	}

	private ObservableList<Produto> arrayProdutoAV;
	public void carregarTableProdAV() {
		ProdutoDAO prodDAO = new ProdutoDAO();
		arrayProdutoAV = FXCollections.observableArrayList(prodDAO.readProdAV());
		
		columnIndice.setCellValueFactory(new PropertyValueFactory<>("idProduto"));
		columnNome2.setCellValueFactory(new PropertyValueFactory<>("nomeProduto"));
		columnCodBarra2.setCellValueFactory(new PropertyValueFactory<>("codBarra"));
		columnTipoUn2.setCellValueFactory(new PropertyValueFactory<>("tipoUn"));
		columnDataVal.setCellValueFactory(new PropertyValueFactory<>("dataVal"));
		
		tableProdPV.setItems(arrayProdutoAV);

	}

	private ObservableList<Produto> arrayProdutoEB;
	public void carregarTableProdEB() {
		ProdutoDAO prodDAO = new ProdutoDAO();
		arrayProdutoEB = FXCollections.observableArrayList(prodDAO.readProdEB());
		
		columnId.setCellValueFactory(new PropertyValueFactory<>("idProduto"));
		columnNome.setCellValueFactory(new PropertyValueFactory<>("nomeProduto"));
		columnCodBarra.setCellValueFactory(new PropertyValueFactory<>("codBarra"));
		columnTipoUn.setCellValueFactory(new PropertyValueFactory<>("tipoUn"));
		columnEstoque.setCellValueFactory(new PropertyValueFactory<>("estoque"));
		
		tableProdEB.setItems(arrayProdutoEB);

	}














}
