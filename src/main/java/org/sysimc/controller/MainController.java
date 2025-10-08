package org.sysimc.controller;


import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import java.net.URL;
import java.util.ResourceBundle;

import org.sysimc.Model.Pessoa;


public class MainController implements Initializable {


    @FXML
    public TextField txtNome;
    @FXML
    public TextField txtAltura;
    @FXML
    public TextField txtPeso;


    @FXML
    public Label lblIMC;
    @FXML
    public Label lblClassificacao;


    @FXML
    private TableView<Pessoa> tableView;
    @FXML
    private TableColumn<Pessoa, String> colId;
    @FXML
    private TableColumn<Pessoa, String> colNome;
    @FXML
    private TableColumn<Pessoa, Double> colAltura;
    @FXML
    private TableColumn<Pessoa, Double> colPeso;
    @FXML
    private TableColumn<Pessoa, Double> colIMC;

    private ObservableList<Pessoa> listaPessoas = FXCollections.observableArrayList();




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        colId.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colAltura.setCellValueFactory(new PropertyValueFactory<>("altura"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colIMC.setCellValueFactory(new PropertyValueFactory<>("imc"));


        tableView.setItems(listaPessoas);
    }



    @FXML
    private void onCalcularIMCClick(ActionEvent event) {

        try {

            double altura = Double.parseDouble(this.txtAltura.getText().replace(",", "."));
            double peso = Double.parseDouble(this.txtPeso.getText().replace(",", "."));
            String nome = this.txtNome.getText();


            Pessoa novaPessoa = new Pessoa(nome, altura, peso);


            this.lblIMC.setText(String.format("%.2f", novaPessoa.getImc()));
            this.lblClassificacao.setText(novaPessoa.getClassificacao());

        } catch (NumberFormatException e) {
            this.lblClassificacao.setText("Erro: Preencha altura e peso com números.");
            this.lblIMC.setText("ERRO");
        }
    }


    @FXML
    private void onSalvarClick(ActionEvent event) {
        try {
            double altura = Double.parseDouble(this.txtAltura.getText().replace(",", "."));
            double peso = Double.parseDouble(this.txtPeso.getText().replace(",", "."));
            String nome = this.txtNome.getText();

            if (nome.trim().isEmpty() || altura <= 0 || peso <= 0) {
                this.lblClassificacao.setText("Erro: Preencha nome, altura e peso corretamente para salvar.");
                return;
            }

            Pessoa pessoaASalvar = new Pessoa(nome, altura, peso);


            listaPessoas.add(pessoaASalvar);


            txtNome.clear();
            txtAltura.clear();
            txtPeso.clear();
            lblIMC.setText("00.00");
            lblClassificacao.setText("Registro Salvo!");

        } catch (NumberFormatException e) {
            this.lblClassificacao.setText("Erro ao salvar: Verifique os campos numéricos.");
        }
    }


    @FXML
    private void onCarregarDadosClick(ActionEvent event) {
        tableView.setItems(listaPessoas);
        this.lblClassificacao.setText("Dados Carregados na Tabela.");
    }
}
