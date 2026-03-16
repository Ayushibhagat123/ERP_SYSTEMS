import { useEffect, useState } from "react";

function SalesOrders() {
  const [orders, setOrders] = useState([]);
  const [customerName, setCustomerName] = useState("");
  const [productId, setProductId] = useState("");
  const [quantity, setQuantity] = useState("");

  const token = localStorage.getItem("token");

  useEffect(() => {
    fetch("http://localhost:8080/api/sales-orders", {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    })
      .then((res) => res.json())
      .then(setOrders)
      .catch(console.error);
  }, []);

  const createOrder = () => {
    fetch("http://localhost:8080/api/sales-orders", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify({
        customerName,
        productId,
        quantity,
      }),
    }).then(() => window.location.reload());
  };

  return (
    <div>
      <h2>Sales Orders</h2>

      <h4>Create Sales Order</h4>
      <input placeholder="Customer Name" onChange={e => setCustomerName(e.target.value)} />
      <input placeholder="Product ID" onChange={e => setProductId(e.target.value)} />
      <input placeholder="Quantity" onChange={e => setQuantity(e.target.value)} />
      <button onClick={createOrder}>Create</button>

      <hr />

      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Customer</th>
            <th>Product</th>
            <th>Qty</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          {orders.map(o => (
            <tr key={o.id}>
              <td>{o.id}</td>
              <td>{o.customerName}</td>
              <td>{o.productId}</td>
              <td>{o.quantity}</td>
              <td>{o.status}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default SalesOrders;
