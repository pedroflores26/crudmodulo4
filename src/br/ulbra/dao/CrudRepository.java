package br.ulbra.dao;

import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author qijef
 */
public interface CrudRepository<T> {

    void salvar(T obj) throws SQLException;

    T buscarPorId(int id) throws SQLException;

    List<T> listar() throws SQLException;

    void atualizar(T obj) throws SQLException;

    void remover(int id) throws SQLException;

}
