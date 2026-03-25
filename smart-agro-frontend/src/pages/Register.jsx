import { useState } from "react";
import "../styles/auth.css";
import { Link } from "react-router-dom";

import { registerFarmer, registerLabour } from "../services/authService";

function Register(){

  const [role,setRole] = useState("FARMER");

  const [form,setForm] = useState({
    name:"",
    email:"",
    password:"",
    village:"",
    district:"",
    landArea:"",
    soilType:"",
    irrigationType:"",
    skill:"",
    dailyWage:"",
    latitude:"",
    longitude:""
  });

  const handleChange = (e)=>{
    setForm({...form,[e.target.name]:e.target.value});
  }

  const handleSubmit = async(e)=>{
    e.preventDefault();

    if(role==="FARMER"){
      await registerFarmer(form);
    }else{
      await registerLabour(form);
    }

    alert("Registration Successful");
  }

  return(

    <div className="auth-container">

      <form className="auth-form" onSubmit={handleSubmit}>

        <h2>Create Account</h2>

        {/* Role Selector */}

        <div className="role-switch">

          <button
            type="button"
            className={role==="FARMER" ? "active":""}
            onClick={()=>setRole("FARMER")}
          >
            Farmer
          </button>

          <button
            type="button"
            className={role==="LABOUR" ? "active":""}
            onClick={()=>setRole("LABOUR")}
          >
            Labour
          </button>

        </div>

        <input name="name" placeholder="Name" onChange={handleChange}/>
        <input name="email" placeholder="Email" onChange={handleChange}/>
        <input name="password" type="password" placeholder="Password" onChange={handleChange}/>
        <input name="village" placeholder="Village" onChange={handleChange}/>

        {role==="FARMER" && (
          <>
            <input name="district" placeholder="District" onChange={handleChange}/>
            <input name="landArea" placeholder="Land Area" onChange={handleChange}/>
            <input name="soilType" placeholder="Soil Type" onChange={handleChange}/>
            <input name="irrigationType" placeholder="Irrigation Type" onChange={handleChange}/>
          </>
        )}

        {role==="LABOUR" && (
          <>
            <input name="skill" placeholder="Skill" onChange={handleChange}/>
            <input name="dailyWage" placeholder="Daily Wage" onChange={handleChange}/>
            <input name="latitude" placeholder="Latitude" onChange={handleChange}/>
            <input name="longitude" placeholder="Longitude" onChange={handleChange}/>
          </>
        )}

        <button className="register-btn">
          Register as {role}
        </button>

        <p className="auth-links">
  Already have an account? <Link to="/login">Login here</Link>
</p>

      </form>

    </div>
  )
}

export default Register;