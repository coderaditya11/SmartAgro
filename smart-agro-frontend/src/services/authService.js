const API = "http://localhost:8080/api/auth";

export const registerFarmer = async (data) => {

  const res = await fetch(`${API}/register/farmer`,{
    method:"POST",
    headers:{
      "Content-Type":"application/json"
    },
    body:JSON.stringify(data)
  });

  if(!res.ok){
    throw new Error("Farmer registration failed");
  }

  return res.json();
};



export const registerLabour = async (data) => {

  const res = await fetch(`${API}/register/labour`,{
    method:"POST",
    headers:{
      "Content-Type":"application/json"
    },
    body:JSON.stringify(data)
  });

  if(!res.ok){
    throw new Error("Labour registration failed");
  }

  return res.json();
};



export const loginUser = async (data) => {

  const res = await fetch(`${API}/login`,{
    method:"POST",
    headers:{
      "Content-Type":"application/json"
    },
    body:JSON.stringify(data)
  });

  if(!res.ok){
    throw new Error("Invalid email or password");
  }

  return res.json();
};