import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [loggedIn, setLoggedIn] = useState(false);
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const res = await fetch("http://localhost:8080/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
      });

      if (res.ok) {
        const token = await res.text();
        localStorage.setItem("token", token);
        setLoggedIn(true);
        navigate("/dashboard", { replace: true });
      } else {
        const msg = await res.text();
        alert(`Login failed: ${msg || res.status}`);
      }
    } catch (err) {
      alert(`Network error: ${err.message}`);
    }
  };

  const handleLogout = () => {
    localStorage.removeItem("token"); // ✅ remove JWT
    setLoggedIn(false);
    alert("Logged out!");
  };

  return (
    <div className="flex justify-center items-center min-h-screen bg-gray-100">
      {!loggedIn ? (
        <form onSubmit={handleLogin} className="bg-white p-6 rounded-lg shadow-md w-80">
          <h2 className="text-xl font-bold mb-4">Login</h2>
          <input
            type="email"
            placeholder="Email"
            className="w-full mb-3 p-2 border rounded"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
          <input
            type="password"
            placeholder="Password"
            className="w-full mb-3 p-2 border rounded"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
          <button className="w-full bg-blue-600 text-white py-2 rounded hover:bg-blue-700">
            Login
          </button>
        </form>
      ) : (
        <div className="flex flex-col items-center">
          <p className="mb-4 text-lg">You are logged in!</p>
          <button
            onClick={handleLogout}
            className="px-4 py-2 bg-red-600 text-white rounded hover:bg-red-700"
          >
            Logout
          </button>
        </div>
      )}
    </div>
  );
}



