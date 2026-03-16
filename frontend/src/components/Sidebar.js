import "./Sidebar.css";

export default function Sidebar() {
  const role = localStorage.getItem("role");

  return (
    <ul>
      <li>Dashboard</li>
      <li>Products</li>
      {role === "ADMIN" && <li>Users</li>}
      {role !== "USER" && <li>Reports</li>}
    </ul>
  );
}
