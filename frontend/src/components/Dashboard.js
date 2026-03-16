import { useEffect, useState } from "react";

function Dashboard() {
  const [data, setData] = useState({});
  const token = localStorage.getItem("token");

  useEffect(() => {
    fetch("http://localhost:8080/api/dashboard", {
      headers: { Authorization: `Bearer ${token}` }
    })
      .then(res => res.json())
      .then(setData);
  }, []);

  return (
    <div>
      <h2>Dashboard</h2>

      <div className="cards">
        <div className="card">Total Sales: ₹{data.totalSales}</div>
        <div className="card">Pending Invoices: {data.pendingInvoices}</div>
        <div className="card">Low Stock Products: {data.lowStockProducts}</div>
        <div className="card">Total Orders: {data.totalOrders}</div>
      </div>
    </div>
  );
}

export default Dashboard;
