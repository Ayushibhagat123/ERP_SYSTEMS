import { useEffect, useState } from "react";
import "./App.css";
import Sidebar from "./components/Sidebar";
import Login from "./Login";
import SalesOrders from "./pages/SalesOrders";

function App() {
  const [products, setProducts] = useState([]);
  const [token, setToken] = useState(localStorage.getItem("token"));
  const path = window.location.pathname;
  {path === "/sales-orders" && <SalesOrders />}
  // Decode role from JWT
  const role = token
    ? JSON.parse(atob(token.split(".")[1])).role
    : null;

  useEffect(() => {
    if (!token) return;

    fetch("http://localhost:8080/api/products", {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then(setProducts)
      .catch(console.error);
  }, [token]);

  // If not logged in → show login page
  if (!token) {
    return <Login setToken={setToken} />;
  }

  return (
    <>
      <Sidebar role={role} />

      <div className="container" style={{ marginLeft: "220px" }}>
        <h2>ERP – Products</h2>

        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Product Name</th>
              <th>Stock</th>
            </tr>
          </thead>
          <tbody>
            {products.length === 0 ? (
              <tr>
                <td colSpan="3">No products found</td>
              </tr>
            ) : (
              products.map((p) => (
                <tr key={p.id}>
                  <td>{p.id}</td>
                  <td>{p.name}</td>
                  <td>{p.stock}</td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </>
  );
}

export default App;
