/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public void cadastrarProduto (ProdutosDTO produto){
      conn = new conectaDAO().connectDB();

    try {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, produto.getNome());
        pstm.setInt(2, produto.getValor());
        pstm.setString(3, produto.getStatus());

        pstm.execute();

        JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null, "Erro ao cadastrar: " + erro);
    }
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){
        listagem.clear();

    String sql = "SELECT id, nome, valor, status FROM produtos";

    try (Connection conexao = new conectaDAO().connectDB();
         PreparedStatement stmt = conexao.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            ProdutosDTO produto = new ProdutosDTO();

            produto.setId(rs.getInt("id"));
            produto.setNome(rs.getString("nome"));
            produto.setValor(rs.getInt("valor"));
            produto.setStatus(rs.getString("status"));

            listagem.add(produto);
        }

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos: " + erro.getMessage());
    }

    return listagem;
    }
    
    public void venderProduto(Integer id) {
    conn = new conectaDAO().connectDB();

    try {
        String sql = "UPDATE produtos SET status = ? WHERE id = ?";

        PreparedStatement pstm = conn.prepareStatement(sql);

        pstm.setString(1, "Vendido");
        pstm.setInt(2, id);

        pstm.executeUpdate();

        JOptionPane.showMessageDialog(null,
                "Produto vendido com sucesso!");

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null,
                "Erro ao vender produto: " + erro.getMessage());
    }
}
    
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {

    ArrayList<ProdutosDTO> vendidos = new ArrayList<>();

    String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = ?";

    try (Connection conexao = new conectaDAO().connectDB();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setString(1, "Vendido");

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                vendidos.add(produto);
            }
        }

    } catch (Exception erro) {
        JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos vendidos: " + erro.getMessage());
    }

    return vendidos;
}
}

