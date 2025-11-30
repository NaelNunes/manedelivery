package org.example.javafx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.javafx.db.dals.PedidoDAL;
import org.example.javafx.db.entidades.Pedido;
import org.example.javafx.reports.PedidoReports;

import java.util.List;

public class MenuController {

    @FXML
    void onCadCategoria(ActionEvent event) {

    }

    @FXML
    void onCadMarca(ActionEvent event) {

    }

    @FXML
    void onCadProduto(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("tab-produto-view.fxml"));
            Stage stage=new Stage();
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Gerenciamento de produtos");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }



    @FXML
    void onNovoPedido(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("novo-pedido-view.fxml"));
            Stage stage=new Stage();
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Cadastro de pedidos");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void onSair(ActionEvent event) {

    }

    @FXML
    void onSobre(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sobre...");
        alert.setHeaderText("ManeDeliveryFX");
        alert.setContentText("Desenvolvido por:\nGuilherme Sales\nIgor\nLais\n\nFIPP, 2025");
        alert.showAndWait();

    }

    public void onCadTipoPagamento(ActionEvent actionEvent) {
    }

    public void onGerenciarPedido(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("gerenciar-pedidos-view.fxml"));

            Stage stage = new Stage();
            Scene scene = new Scene(fxmlLoader.load());

            stage.setTitle("Gerenciar Pedidos Pendentes");
            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);

            stage.showAndWait();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro de Carregamento");
            alert.setHeaderText("Não foi possível abrir a tela de Gerenciamento.");
            alert.setContentText("Verifique se o arquivo 'gerenciar-pedidos-view.fxml' está no caminho correto.");
            alert.showAndWait();
            throw new RuntimeException(e);
        }
    }

    public void onRelatorio(ActionEvent actionEvent) {
        // Pedir ao usuário para selecionar a data de início e a data final
        PedidoDAL dal=new PedidoDAL();
        List<Pedido> pedidoList=dal.get("ped_data BETWEEN '2025-11-01' AND '2025-11-19'");
        PedidoReports.pedidosPeriodo(pedidoList);
    }
}
