package com.videogamestore.demo.repository;

import com.videogamestore.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProductRepo extends JpaRepository<Product, Long> {
//===============JPQL=========
    //Agrego QUERY de borrado logico JPQL (Explicito)
    @Query("SELECT p FROM Product p WHERE p.active = true")
    List<Product> findAllActiveProducts();

    //Derivide Query (Implicito)
    Optional<Product> findByIdAndActiveTrue(Long id);
    /*Ej con JPQL
    * SELECT p FROM Product p WHERE p.id = :id AND p.active = true
    * Optional<Product> findByIdAndActiveTrue(Long id);
    * Aca no importa el orden del nombre del metodo ya que es ecxplicito
    * y puede tener un nombre diferente el metodo
    * Si lo quisiera cambiar a Native Query:
    @Query(value = "SELECT * FROM product WHERE id = ?1 AND active = true", nativeQuery = true)
    Optional<Product> findByIdAndActiveTrue(Long id);
    * El ?1 es un placeholder que se sustituye dinámicamente */

}
