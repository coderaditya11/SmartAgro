import { useState } from "react";
import { useNavigate,Link } from "react-router-dom";
import "../styles/auth.css";
import { loginUser } from "../services/authService";

function Login(){

  const navigate = useNavigate();

  const [form,setForm] = useState({
    email:"",
    password:""
  });

  const handleChange = (e)=>{
    setForm({...form,[e.target.name]:e.target.value});
  };

  const handleSubmit = async(e)=>{
    e.preventDefault();

    if(!form.email || !form.password){
      alert("Please fill all fields");
      return;
    }

    try{

      const res = await loginUser(form);
      console.log(res);

      if(res.token){
        localStorage.setItem("token",res.token);

        alert("Login successful");

        // redirect to dashboard later
        navigate("/farmer-dashboard");
      }else{
        alert("Invalid credentials");
      }

    }catch(error){
      alert("Login failed");
      console.error(error);
    }
  };

  return(

    <div className="auth-container">

      <form className="auth-form" onSubmit={handleSubmit}>

        <h2>Login</h2>

        <input
          name="email"
          placeholder="Email"
          value={form.email}
          onChange={handleChange}
        />

        <input
          name="password"
          type="password"
          placeholder="Password"
          value={form.password}
          onChange={handleChange}
        />

        <button type="submit">Login</button>

         <p className="auth-links">
          New user? <Link to="/register">Register here</Link>
        </p>

      </form>

    </div>
  );
}

export default Login;