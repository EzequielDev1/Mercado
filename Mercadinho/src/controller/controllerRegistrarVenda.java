package controller;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import dao.ClienteDAO;
import dao.FuncionarioDAO;
import dao.ProdutoDAO;
import dao.VendaDAO;
import dao.VendaProdutoDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import model.Cliente;
import model.Funcionario;
import model.Produto;
import model.Venda;
import model.VendaProduto;

public class controllerRegistrarVenda implements Initializable{

	@FXML
	private Button btAdicionar;

	@FXML
	private Button btCancelar;

	@FXML
	private Button btRegistrar;

	@FXML
	private TableColumn<VendaProduto, String> columnIndice;

	@FXML
	private TableColumn<VendaProduto, String> columnNome;

	@FXML
	private TableColumn<VendaProduto, String> columnPrecoTotal;

	@FXML
	private TableColumn<VendaProduto, String> columnPrecoUn;

	@FXML
	private TableColumn<VendaProduto, String> columnQuantidade;

	@FXML
	private TableColumn<VendaProduto, String> columnTipoUn;

	@FXML
	private TableView<VendaProduto> tableProdutos;

	@FXML
	private TextField txtCPF;

	@FXML
	private TextField txtDesconto;

	@FXML
	private TextField txtVendedor;

	@FXML
	private ChoiceBox<String> txtFormaPGTO;

	@FXML
	private TextField txtNome;

	@FXML
	private TextField txtPrecoUn;

	@FXML
	private TextField txtProduto;

	@FXML
	private TextField txtQuantidade;

	@FXML
	private ChoiceBox<String> txtTipoUn;

	@FXML
	private TextField txtTotalCompra;

	@FXML
	void actionAdicionar(ActionEvent event) {
		if(txtPrecoUn.getText().isEmpty() || txtNome.getText().isEmpty() || 
				txtCPF.getText().isEmpty() || txtQuantidade.getText().isEmpty()) {
			Alert aviso = new Alert(AlertType.ERROR);
			aviso.setTitle("Erro!");
			aviso.setContentText("Preencha os campos corretamente antes de adicionar!");
			aviso.show();	
		}else {
			VendaProduto vendaProduto = new VendaProduto();
			vendaProduto.setIdProduto(txtProduto.getText());
			vendaProduto.setPrecoUn(txtPrecoUn.getText());
			vendaProduto.setTipoUn(txtTipoUn.getValue());
			vendaProduto.setQuantidade(txtQuantidade.getText());

			double desconto = Double.parseDouble(txtDesconto.getText().replace(",", "."));
			double precoUni = Double.parseDouble(txtPrecoUn.getText().replace(",", "."));
			double quantidade = Double.parseDouble(txtQuantidade.getText());

			double precoTotal = precoUni * quantidade - desconto;
			vendaProduto.setPrecoTotal("R$ "+ String.format("%.2f", precoTotal));
			Double totalCompra = Double.parseDouble(txtTotalCompra.getText().replace(",", "."));
			totalCompra = totalCompra + precoTotal;
			txtTotalCompra.setText("" + String.format("%.2f", totalCompra));

			arrayProdutos.add(vendaProduto);
			carregarTableProdutos(arrayProdutos);
			txtProduto.setText("");
			txtPrecoUn.setText("");
			txtDesconto.setText("0,00");
			txtQuantidade.setText("");
			txtTipoUn.setValue("");
		}

	}

	@FXML
	void actionCancelar(ActionEvent event) {
		Stage stage = (Stage) btCancelar.getScene().getWindow();
		stage.close();
	}

	@FXML
	void actionRegistrar(ActionEvent event) {
		Venda venda = new Venda();

		Funcionario funci = new Funcionario();
		FuncionarioDAO funciDAO = new FuncionarioDAO();
		Cliente cliente = new Cliente();
		ClienteDAO cliDAO = new ClienteDAO();
		cliente.setCpfCliente(txtCPF.getText());
		funci.setCpfFuncionario(controllerLogin.funcionario.getCpfFuncionario());

		cliente = cliDAO.search(cliente.getCpfCliente()).get(0);
		funci = funciDAO.search(funci.getCpfFuncionario()).get(0);

		venda.setIdFuncionario(funci.getIdFuncionario());
		venda.setIdCliente(cliente.getIdCliente());
		venda.setValorTotal(txtTotalCompra.getText().replace(",", "."));
		venda.setQuantTotal("" + arrayProdutos.size());

		VendaDAO vendaDAO = new VendaDAO();
		vendaDAO.create(venda);

		venda = vendaDAO.readLastId().get(0);
		
		for(int i = 0; i < arrayProdutos.size(); i ++) {
			VendaProduto vendaProduto = new VendaProduto();
			VendaProdutoDAO vendaPDAo = new VendaProdutoDAO();

			vendaProduto = arrayProdutos.get(i);
			vendaProduto.setIdVenda(venda.getIdVenda());
			vendaProduto.setPrecoTotal(vendaProduto.getPrecoTotal().trim().replace("R$", ""));

           Produto prod = new Produto();
           ProdutoDAO pDAO = new ProdutoDAO();
           prod.setNomeProduto(vendaProduto.getIdProduto());
           prod = pDAO.search(prod.getNomeProduto()).get(0);
           vendaProduto.setIdProduto(prod.getIdProduto());
           
           vendaPDAo.create(vendaProduto);

		}
		
		Alert aviso = new Alert(AlertType.INFORMATION);
		aviso.setTitle("Venda Registrada");
		aviso.setContentText("A venda foi registrada com sucesso!");
		aviso.show();
		arrayProdutos.clear();
		txtProduto.setText("");
		txtPrecoUn.setText("");
		txtDesconto.setText("0,00");
		txtQuantidade.setText("");
		txtTipoUn.setValue("");
		txtNome.setText("");
		txtCPF.setText("");
        txtTotalCompra.setText("0,00");
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		txtTipoUn.getItems().addAll("UN", "KG", "LT", "gm");
		txtFormaPGTO.getItems().addAll("Pix", "Cartão", "Dinheiro");
		txtVendedor.setText(controllerLogin.funcionario.getNomeFuncionario());
		txtVendedor.setEditable(false);
		txtPrecoUn.setEditable(false);
		txtTotalCompra.setText("0,00");
		txtTotalCompra.setEditable(false);
		ClienteDAO clienteDAO = new ClienteDAO();

		String[] listaClientes = new String[clienteDAO.read().size()];
		ArrayList<Cliente> arrayClientes = clienteDAO.read();
		for(int i = 0; i < clienteDAO.read().size(); i++) {
			Cliente cliente = new Cliente();
			cliente = arrayClientes.get(i);
			listaClientes[i] = cliente.getNomeCliente();	
		}
		TextFields.bindAutoCompletion(txtNome, listaClientes).setOnAutoCompleted(event -> actionCPFClick(null));

		ProdutoDAO produtoDAO = new ProdutoDAO();
		String[] listaProdutos = new String[produtoDAO.read().size()];
		ArrayList<Produto> arrayProdutos = produtoDAO.read();
		for(int i = 0; i < produtoDAO.read().size(); i++) {
			Produto produto = new Produto();
			produto = arrayProdutos.get(i);
			listaProdutos[i] = produto.getNomeProduto();	
		}
		TextFields.bindAutoCompletion(txtProduto, listaProdutos).setOnAutoCompleted(event -> actionProdutoClick(null));


	}


	@FXML
	void actionCPFClick(MouseEvent event) {
		if(txtNome.getText().length() > 3) {
			ClienteDAO clienteDAO = new ClienteDAO();
			Cliente cliente = new Cliente();
			cliente.setNomeCliente(txtNome.getText());
			ArrayList<Cliente> clientes = new ArrayList<>();		
			clientes = clienteDAO.search(cliente.getNomeCliente());
			cliente = clientes.get(0);
			txtCPF.setText(cliente.getCpfCliente());
		}else {
			txtCPF.setText("");
		}
	}

	@FXML
	void actionCPFType(KeyEvent event) throws Exception {
		if(txtNome.getText().length() > 3) {
			ClienteDAO clienteDAO = new ClienteDAO();
			Cliente cliente = new Cliente();
			cliente.setNomeCliente(txtNome.getText());
			ArrayList<Cliente> clientes = new ArrayList<>();		
			clientes = clienteDAO.search(cliente.getNomeCliente());	
			cliente = clientes.get(0);	
			txtCPF.setText(cliente.getCpfCliente());					
		}else {
			txtCPF.setText("");
		}
	}


	@FXML
	void actionProdutoClick(MouseEvent event) {
		if(txtProduto.getText().length() > 3) {
			ProdutoDAO produtoDAO = new ProdutoDAO();
			Produto produto = new Produto();
			produto.setNomeProduto(txtProduto.getText());
			ArrayList<Produto> produtos = new ArrayList<>();		
			produtos = produtoDAO.search(produto.getNomeProduto());
			produto = produtos.get(0);
			if(produto != null) {
				txtTipoUn.setValue(produto.getTipoUn());

				double precoUn = Double.parseDouble(produto.getPrecoUn());
				txtPrecoUn.setText(String.format("%.2f", precoUn));	
			}
		}
	}

	@FXML
	void actionProdutoType(KeyEvent event) {
		if(txtProduto.getText().length() > 3) {
			ProdutoDAO produtoDAO = new ProdutoDAO();
			Produto produto = new Produto();
			produto.setNomeProduto(txtProduto.getText());
			ArrayList<Produto> produtos = new ArrayList<>();		
			produtos = produtoDAO.search(produto.getNomeProduto());
			produto = produtos.get(0);
			if(produto != null) {
				txtTipoUn.setValue(produto.getTipoUn());

				double precoUn = Double.parseDouble(produto.getPrecoUn());
				txtPrecoUn.setText(String.format("%.2f", precoUn));	
			}
		}
	}

	@FXML
	void actionQuantidade(KeyEvent event) {
		if(!txtQuantidade.getText().isEmpty()) {
			double quantidade = Double.parseDouble(txtQuantidade.getText());
			double precoUni = Double.parseDouble(txtPrecoUn.getText().replace(",", "."));
			if(quantidade >= 15) {
				double desconto = (precoUni * quantidade) * 0.10;
				txtDesconto.setText("" + String.format("%.2f", desconto));
			}else if(quantidade < 15){
				txtDesconto.setText("0.00");
			}
		}	
	}

	private ArrayList<VendaProduto> arrayProdutos = new ArrayList<>();
	private void carregarTableProdutos(ArrayList<VendaProduto> ArrayProdutos) {
		ObservableList<VendaProduto> produtosVendidos = 
				FXCollections.observableArrayList(ArrayProdutos);
		columnIndice.setCellValueFactory(new PropertyValueFactory<>("idVendaProduto"));
		columnNome.setCellValueFactory(new PropertyValueFactory<>("idProduto"));
		columnQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));	
		columnPrecoUn.setCellValueFactory(new PropertyValueFactory<>("precoUn"));
		columnPrecoTotal.setCellValueFactory(new PropertyValueFactory<>("precoTotal"));
		columnTipoUn.setCellValueFactory(new PropertyValueFactory<>("tipoUn"));

		tableProdutos.setItems(produtosVendidos);
	}	




}
