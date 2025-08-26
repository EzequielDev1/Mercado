package controller;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

import dao.ProdutoDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Produto;

public class controllerCadastroProduto implements Initializable{

	@FXML
	private Button btCancelar;

	@FXML
	private Button btSalvar;

	@FXML
	private TextField txtCodBarra;

	@FXML
	private DatePicker txtDataFab;

	@FXML
	private DatePicker txtDataVal;

	@FXML
	private TextField txtEstoque;

	@FXML
	private TextField txtNome;

	@FXML
	private TextField txtPrecoUn;

	@FXML
	private ChoiceBox<String> txtTipoUn;

	@FXML
	void actionCancelar(ActionEvent event) {

		Stage stage = (Stage) btCancelar.getScene().getWindow();
		stage.close();
	}

	@FXML
	void actionSalvar(ActionEvent event) {
		if(txtNome.getText().equals("") || txtCodBarra.getText().equals("")|| txtPrecoUn.getText().equals("") || 
				txtDataFab.getValue().toString().equals("") || txtDataVal.getValue().toString().equals("")|| 
				txtEstoque.getText().equals("") || txtTipoUn.getValue().equals("")) {
			Alert erro = new Alert(AlertType.ERROR);
			erro.setTitle("Erro!");
			erro.setContentText("Erro ao cadastrar! Verique se os campos foram"
					+ "preenchidos corretamente e tente novamente. ");
			erro.show();
		}else if(!isDouble(txtPrecoUn.getText())){
			Alert erro = new Alert(AlertType.ERROR);
			erro.setTitle("Erro!");
			erro.setContentText("Erro ao cadastrar! Verique se os campos foram"
					+ "preenchidos corretamente e tente novamente. ");
			erro.show();
		}else if(!isDouble(txtEstoque.getText())) {
			Alert erro = new Alert(AlertType.ERROR);
			erro.setTitle("Erro!");
			erro.setContentText("Erro ao cadastrar! Verique se os campos foram"
					+ "preenchidos corretamente e tente novamente. ");
			erro.show();
		}else {
			Produto produto = new Produto();
			ProdutoDAO prodDAO = new ProdutoDAO();
			produto.setNomeProduto(txtNome.getText());
			produto.setCodBarra(txtCodBarra.getText());
			produto.setEstoque(txtEstoque.getText());
			produto.setPrecoUn(txtPrecoUn.getText());
			produto.setTipoUn(txtTipoUn.getValue());
			produto.setDataFab(txtDataFab.getValue().toString());
			produto.setDataVal(txtDataVal.getValue().toString());

			if(controllerRelatorioProdutos.produtoEditar == null) {
				prodDAO.create(produto);

				Alert msg = new Alert(AlertType.INFORMATION);
				msg.setTitle("Sucesso!");
				msg.setContentText("Produto cadastrado com sucesso! ");
				msg.show();
				Stage stage = (Stage) btSalvar.getScene().getWindow();
				stage.close();
			}else {
				prodDAO.update(produto);

				Alert msg = new Alert(AlertType.INFORMATION);
				msg.setTitle("Sucesso!");
				msg.setContentText("Produto atualizado com sucesso! ");
				msg.show();
				Stage stage = (Stage) btSalvar.getScene().getWindow();
				stage.close();
			}

		}


	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		txtTipoUn.getItems().add("UN");
		txtTipoUn.getItems().add("KG");
		txtTipoUn.getItems().add("LT");
		txtTipoUn.getItems().add("gm");

		if(controllerRelatorioProdutos.produtoEditar!=null) {
			Produto produto = new Produto();
			produto = controllerRelatorioProdutos.produtoEditar;
			txtNome.setText(produto.getNomeProduto());
			txtCodBarra.setText(produto.getCodBarra());
			txtEstoque.setText(produto.getEstoque());
			txtTipoUn.setValue(produto.getTipoUn());;
			txtPrecoUn.setText(produto.getPrecoUn());

			String dataFab = produto.getDataFab();
			dataFab = dataFab.replace("-", "/");
			DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy/MM/dd");
			LocalDate localDate = LocalDate.parse(dataFab, format);
			txtDataFab.setValue(localDate);

			String dataVal = produto.getDataVal();
			dataVal = dataVal.replace("-", "/");
			DateTimeFormatter format2 = DateTimeFormatter.ofPattern("yyyy/MM/dd");
			LocalDate localDate2 = LocalDate.parse(dataVal, format2);
			txtDataVal.setValue(localDate2);
		}

	}


	public static boolean isDouble(String valor) {
		if (valor == null || valor.trim().isEmpty()) {
			return false;
		}
		try {
			Double.parseDouble(valor);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}



}
