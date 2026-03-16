import { useState } from "react";

export default function ProductForm() {
  const [name, setName] = useState("");
  const [stock, setStock] = useState("");

  const save = () => {
    fetch("http://localhost:8080/api/products", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ name, stock })
    }).then(() => window.location.reload());
  };

  return (
    <div>
      <h3>Add Product</h3>
      <input placeholder="Name" onChange={e => setName(e.target.value)} />
      <input placeholder="Stock" onChange={e => setStock(e.target.value)} />
      <button onClick={save}>Save</button>
    </div>
  );
}
