import { useEffect, useState } from "react";
import API from "../api/axios";

export default function Products() {
  const [products, setProducts] = useState([]);
  const [form, setForm] = useState({});
  const [editId, setEditId] = useState(null); 
  const [error, setError] = useState("");

  const fetchProducts = async () => {
    const res = await API.get("/products");
    setProducts(res.data);
  };

  useEffect(() => {
    fetchProducts();
  }, []);

const saveProduct = async () => {
  try {
    if (editId) {
      await API.put(`/products/${editId}`, form);
      setEditId(null);
    } else {
      await API.post("/products", form);
    }

    setForm({});
    setError("");
    fetchProducts();

  } catch (err) {
    if (err.response?.status === 403) {
      setError("You don’t have permission to update");
    } else {
      setError("Something went wrong");
    }
  }
};

const deleteProduct = async (id) => {
  try {
    await API.delete(`/products/${id}`);
    fetchProducts();
  } catch (err) {
    if (err.response?.status === 403) {
      setError("You don’t have permission to delete");
    } else {
      setError("Something went wrong");
    }
  }
};

const editProduct = (product) => {
  setForm(product);
  setEditId(product.id);
};

  return (
    
    <div>
      <h2>Products</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}

      <input
  placeholder="Name"
  value={form.name || ""}
  onChange={(e) => setForm({ ...form, name: e.target.value })}
/>

<input
  placeholder="Description"
  value={form.description || ""}
  onChange={(e) => setForm({ ...form, description: e.target.value })}
/>

<input
  placeholder="Price"
  value={form.price || ""}
  onChange={(e) => setForm({ ...form, price: e.target.value })}
/>

      <button onClick={saveProduct}>
        {editId ? "Update Product" : "Add Product"}
      </button>

      <ul>
  {products.map((p) => (
    <li key={p.id}>
      {p.name} - {p.price}

      <button onClick={() => editProduct(p)}>
        Edit
      </button>

      <button onClick={() => deleteProduct(p.id)}>
        Delete
      </button>
    </li>
  ))}
</ul>
    </div>
  );
}