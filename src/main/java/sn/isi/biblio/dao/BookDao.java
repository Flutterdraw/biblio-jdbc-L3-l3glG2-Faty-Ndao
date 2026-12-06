package sn.isi.biblio.dao;

import java.util.List;
import java.util.Optional;

public interface BookDao<T, ID> {
    T save(T entity);
    // INSERT, renvoie l'entité avec son id généré
    Optional<T> findById(ID id);
    Optional<T> findByTitle(String keyword);
    List<T> findAll();
    boolean update(T entity);
    boolean deleteById(ID id);
}
