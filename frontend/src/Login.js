import { useState } from "react";

export default function Login({ onLogin }) {
  const [username, setU] = useState("");
  const [password, setP] = useState("");

  const login = async () => {
    const res = await fetch("http://localhost:8080/auth/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ username, password })
    });

    const data = await res.json();
    localStorage.setItem("token", data.token);
    localStorage.setItem("role", data.role);
    onLogin();
  };

  return (
    <>
      <input placeholder="Username" onChange={e => setU(e.target.value)} />
      <input placeholder="Password" type="password" onChange={e => setP(e.target.value)} />
      <button onClick={login}>Login</button>
    </>
  );
}
