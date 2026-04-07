# Diagramas UML - Relaciones de Entidades

## 📊 Diagrama ANTES de los cambios

```mermaid
classDiagram
    class Customer {
        -Long customer_id
        -String name
        -String lastName
        -String national_id
    }
    
    class Sale {
        -Long id_sale
        -LocalDate dateSale
        -Double price
        -List~Product~ productsList
        -Customer oneCustomer
    }
    
    class Product {
        -Long id_prod
        -String name
        -String brand
        -Double cost
        -int availableQuantity
        -Sale sale
    }
    
    Customer "1" --> "*" Sale : oneCustomer (ManyToOne unidireccional)
    Sale "1" --> "*" Product : productsList (OneToMany bidireccional)
    Product "*" --> "1" Sale : sale (ManyToOne)
    
    note for Sale "FetchType.EAGER en productsList"
    note for Product "Product está atado a una sola venta"
    note for Customer "No tiene relación bidireccional con Sale"
```

### Relaciones ANTES:
- **Customer → Sale**: `@ManyToOne` unidireccional (solo desde Sale)
- **Sale → Product**: `@OneToMany` bidireccional con `@ManyToOne` desde Product
- **Problema**: Un Product solo puede pertenecer a una Sale (no puede reutilizarse)

---

## 📊 Diagrama DESPUÉS de los cambios

```mermaid
classDiagram
    class Customer {
        -Long customer_id
        -String name
        -String lastName
        -String national_id
        -List~Sale~ sales
    }
    
    class Sale {
        -Long id_sale
        -LocalDate dateSale
        -Double price
        -Customer customer
        -List~SaleItem~ items
    }
    
    class SaleItem {
        -Long id
        -Sale sale
        -Product product
        -int quantity
        -Double unitPrice
    }
    
    class Product {
        -Long id_prod
        -String name
        -String brand
        -Double cost
        -int availableQuantity
        -List~SaleItem~ saleItems
    }
    
    Customer "1" --> "*" Sale : sales (OneToMany bidireccional)
    Sale "*" --> "1" Customer : customer (ManyToOne)
    Sale "1" --> "*" SaleItem : items (OneToMany bidireccional)
    SaleItem "*" --> "1" Sale : sale (ManyToOne)
    SaleItem "*" --> "1" Product : product (ManyToOne)
    Product "1" --> "*" SaleItem : saleItems (OneToMany bidireccional)
    
    note for SaleItem "Tabla intermedia que permite:\n- Un producto en múltiples ventas\n- Guardar precio histórico\n- Guardar cantidad por venta"
    note for Sale "FetchType.LAZY en items"
    note for Customer "Ahora tiene relación bidireccional con Sale"
    note for Product "Product es catálogo independiente"
```

### Relaciones DESPUÉS:
- **Customer ↔ Sale**: Bidireccional (`@OneToMany` en Customer, `@ManyToOne` en Sale)
- **Sale ↔ SaleItem**: Bidireccional (`@OneToMany` en Sale, `@ManyToOne` en SaleItem)
- **Product ↔ SaleItem**: Bidireccional (`@OneToMany` en Product, `@ManyToOne` en SaleItem)
- **Ventaja**: Un Product puede estar en múltiples Sale a través de SaleItem

---

## 🔄 Comparación de Modelos

### Modelo ANTES:
```
Customer (1) ────────< (N) Sale (1) ────────< (N) Product
```

**Problemas:**
- ❌ Product atado a una sola Sale
- ❌ No se puede guardar cantidad por producto en la venta
- ❌ No se guarda precio histórico
- ❌ Duplicación de datos de productos

### Modelo DESPUÉS:
```
Customer (1) ────────< (N) Sale (1) ────────< (N) SaleItem (N) ────────> (1) Product
```

**Ventajas:**
- ✅ Product es catálogo independiente
- ✅ Un Product puede estar en múltiples Sale
- ✅ Se guarda cantidad (`quantity`) y precio histórico (`unitPrice`)
- ✅ Base de datos normalizada (3FN)
- ✅ Relaciones bidireccionales donde es útil

---

## 📋 Resumen de Cambios

| Aspecto | ANTES | DESPUÉS |
|---------|-------|---------|
| **Entidades** | 3 (Customer, Sale, Product) | 4 (Customer, Sale, SaleItem, Product) |
| **Customer-Sale** | Unidireccional | **Bidireccional** ✅ |
| **Sale-Product** | Directa (1-N) | Indirecta vía SaleItem |
| **Product reutilizable** | ❌ No | ✅ Sí |
| **Precio histórico** | ❌ No | ✅ Sí (en SaleItem.unitPrice) |
| **Cantidad por venta** | ❌ No | ✅ Sí (en SaleItem.quantity) |
| **FetchType en colecciones** | EAGER | **LAZY** ✅ |
| **Estrategia de IDs** | Mixta (IDENTITY/SEQUENCE) | **Homogénea (SEQUENCE)** ✅ |
