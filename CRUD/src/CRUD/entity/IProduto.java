package CRUD.entity;

import java.sql.SQLException;
import java.util.List;

public interface IProduto {
    
    public void insertProduto(Produto p) throws ClassNotFoundException, SQLException;
    public void updateProduto(Produto p) throws ClassNotFoundException, SQLException;
    public void deleteProduto(Produto p) throws ClassNotFoundException, SQLException;
    public Produto findOneProduto(Produto p) throws ClassNotFoundException, SQLException;
    public List<Produto> findAllProduto() throws ClassNotFoundException, SQLException;
}