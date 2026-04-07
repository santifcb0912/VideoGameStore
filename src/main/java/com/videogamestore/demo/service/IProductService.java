package com.videogamestore.demo.service;


import com.videogamestore.demo.dto.ProductDTO;
import com.videogamestore.demo.model.Product;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public interface IProductService {


    ProductDTO saveProd(ProductDTO prodDTO);


    List<ProductDTO> getProdList();


    void deleteProd(Long id);

    ProductDTO updateProd( Long id, ProductDTO prodDTO);
}
