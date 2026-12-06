package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.LogHistoricoModel;
import com.example.projetomuseutrezedemaio.repository.LogHistoricoDAO;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;

public class LogHistoricoController {

    @FXML private TableView<LogHistoricoModel> tabelaHistorico;

    @FXML private TableColumn<LogHistoricoModel, Integer> colunaId;
    @FXML private TableColumn<LogHistoricoModel, String> colunaUsuario;
    @FXML private TableColumn<LogHistoricoModel, String> colunaAcao;
    @FXML private TableColumn<LogHistoricoModel, String> colunaEntidade;
    @FXML private TableColumn<LogHistoricoModel, String> colunaDescricao;
    @FXML private TableColumn<LogHistoricoModel, String> colunaData;

    private LogHistoricoDAO historicoDAO = new LogHistoricoDAO();

    @FXML
    public void initialize() {

        colunaId.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());

        colunaUsuario.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUsuario_id().getNome()));

        colunaAcao.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getAcao()));

        colunaEntidade.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEntidade()));

        colunaDescricao.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescricao()));

        colunaData.setCellValueFactory(cellData -> {
            if (cellData.getValue().getData_hora() == null) {
                return new SimpleStringProperty("");
            }
            String data = cellData.getValue().getData_hora().format(
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
            );

            return new SimpleStringProperty(data);
        });

        carregarHistorico();
    }

    private void carregarHistorico() {

        try {
            tabelaHistorico.setItems(FXCollections.observableArrayList(historicoDAO.listarHistorico()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void atualizarHistorico() {
        carregarHistorico();
    }
    @FXML
    private void voltar() {
        Stage stage = (Stage) tabelaHistorico.getScene().getWindow();
        stage.close();
    }
}
