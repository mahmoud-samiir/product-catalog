
import React, { useEffect, useState } from 'react';
import ProductList from './ProductList';
import CategoryFilter from './CategoryFilter';

const App = () => {
  const [products, setProducts] = useState([]);
  const [categories, setCategories] = useState([]);

  const [selectedCategory, setSelectedCategory] = useState(null);
  const [searchTerm, setSearchTerm] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");
  const [error, setError] = useState(null);

  useEffect(() => {

    fetch("http://localhost:8080/api/products")
      .then(res => {
        if (!res.ok) {
          throw new Error("Failed to fetch products");
        }
        return res.json();
      })
      .then(data => setProducts(data))
      .catch(err => setError(err.message));
 
      fetch("http://localhost:8080/api/categories")
      .then(res => {
        if (!res.ok) {
          throw new Error("Failed to fetch categories");
        }
        return res.json();
      })
      .then(data => setCategories(data))
      .catch(err => setError(err.message));
  }, []);

const handleSearchChange = (event) => {
  setSearchTerm(event.target.value);
};

const handleSortChange = (event) => {
  setSortOrder(event.target.value);
};

const handleCategorySelect = (categoryId) => {
  setSelectedCategory(categoryId ? Number(categoryId) : null);
};

const filteredProducts = products
  .filter(product => {
    return (
      (selectedCategory ? product.category.id === selectedCategory : true)
    && product.name.toLowerCase().includes(searchTerm.toLowerCase())
    );
  })
  .sort((a, b) => {
    if (sortOrder === "asc") {
      return a.price - b.price;
    } else {
      return b.price - a.price;
    }
  });

  return (
    <div className="container my-4">
      <h1 className="mb-4">Product Catalog</h1>

      <div className='row align-items-center mb-4'>
        <div className='col-md-3 col-sm-12 mb-2'>
          <CategoryFilter categories={categories} onSelect={handleCategorySelect}  />
        </div>
        <div className='col-md-5 col-sm-12 mb-2'>
          <input
            type='text'
            className='form-control'
            placeholder='Search products...'
            onChange={handleSearchChange}
          />
        </div>

        <div className='col-md-4 col-sm-12 mb-2'>
          <select
            className='form-control' onChange={handleSearchChange}>
            <option value="asc">Sort by price (Low to High)</option>
            <option value="desc">Sort by price (High to Low)</option>
          </select>
        </div>

      </div>

      <div>
        {filteredProducts.length ? (
          <ProductList products={filteredProducts} />
        ) : (
          <p>No products found</p>
        )}
      </div>

      {error ? (
        <p style={{ color: 'red' }}>Error: {error}</p>
      ) : products.length === 0 ? (
        <p>No products available</p>
      ) : (
        <ProductList products={products} />
      )}
    </div>
  );
};


export default App;


