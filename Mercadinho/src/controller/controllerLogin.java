package controller;

import java.io.IOException;

import application.Main;
import dao.FuncionarioDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import model.Funcionario;

public class controllerLogin {

    @FXML
    private Button btLogin;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUser;

    static Funcionario funcionario = new Funcionario();
	FuncionarioDAO funcDAO = new FuncionarioDAO();
    
    @FXML
    void actionLogin(ActionEvent event) throws IOException {
    	String usuario = txtUser.getText();
    	String passowrd = txtPassword.getText();
    	funcionario = funcDAO.autenticarUser(usuario, passowrd);
    	if(funcionario.getCpfFuncionario()!=null) { // Abertura do IF
    	if(usuario.equals("") || passowrd.equals("")) {
    		Alert aviso = new Alert(AlertType.ERROR);
    		aviso.setTitle("Erro ao realizar login!");
    		aviso.setContentText("Verifique se as informações estão corretas e tente novamente!");
    		aviso.show();
    		
    	}else if(funcionario.getCpfFuncionario().equals(usuario) && funcionario.getSenha().equals(passowrd)){
    		Alert saudacao = new Alert(AlertType.INFORMATION);
    		saudacao.setHeaderText("Seja bem vindo!");
    		saudacao.setContentText("Seja bem vindo de volta "+ funcionario.getNomeFuncionario() + "!");
    		saudacao.show();
    		Main.TelaHome();
    	} // Fechamento do IF
    	}else {
    		Alert aviso = new Alert(AlertType.ERROR);
    		aviso.setTitle("Erro ao realizar login!");
    		aviso.setContentText("Verifique se as informações estão corretas e tente novamente!");
    		aviso.show();
    	} 		
    }
    

}
