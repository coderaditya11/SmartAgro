import { useState } from "react";
import Navbar from "../components/Navbar";
import Sidebar from "../components/FarmerSidebar";
import "../styles/MachinesPage.css";

function MachinesPage() {

  // Recommendation form
  const [searchForm, setSearchForm] = useState({
    purpose: "",
    landArea: "",
    soilType: ""
  });

  const [machines, setMachines] = useState([]);

  // Add machine form
  const [machineForm, setMachineForm] = useState({
    name: "",
    category: "",
    purpose: "",
    capacityPerHour: "",
    rentPricePerHour: "",
    soilTypeSupported: "",
    district: "",
    state: "",
    ownerId: 1
  });

  // Handle search form change
  const handleSearchChange = (e) => {
    setSearchForm({
      ...searchForm,
      [e.target.name]: e.target.value
    });
  };

  // Call recommendation API
  const handleSearch = async () => {
    try {

      const response = await fetch(
        `http://localhost:8080/api/machines/recommend?purpose=${searchForm.purpose}&landArea=${searchForm.landArea}&soilType=${searchForm.soilType}`
      );

      const data = await response.json();
      setMachines(data);

    } catch (error) {
      console.error("Error fetching machines:", error);
    }
  };

  // Handle add machine form change
  const handleMachineChange = (e) => {
    setMachineForm({
      ...machineForm,
      [e.target.name]: e.target.value
    });
  };

  // Add machine API
  const handleAddMachine = async () => {

    try {

      const response = await fetch(
        "http://localhost:8080/api/machines/add",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify(machineForm)
        }
      );

      const message = await response.text();
      alert(message);

    } catch (error) {
      console.error("Error adding machine:", error);
    }

  };

  return (

    <div className="machines-page">

      <Navbar />

      <div className="machines-body">

        <Sidebar />

        <div className="machines-content">

          {/* MACHINE RECOMMENDATION */}

          <h2>Find Machines For Your Farm</h2>

          <div className="machine-search">

            <input
              name="purpose"
              placeholder="Purpose (ploughing, seeding)"
              onChange={handleSearchChange}
            />

            <input
              name="landArea"
              placeholder="Land Area (acres)"
              onChange={handleSearchChange}
            />

            <input
              name="soilType"
              placeholder="Soil Type"
              onChange={handleSearchChange}
            />

            <button onClick={handleSearch}>
              Find Machines
            </button>

          </div>


          {/* MACHINE RESULTS */}

          <div className="machine-results">

            {machines.map((machine, index) => (

              <div className="machine-card" key={index}>

                <h3>{machine.machineName}</h3>
                <p>Category: {machine.category}</p>
                <p>Capacity/hour: {machine.capacityPerHour}</p>
                <p>Hours Required: {machine.hoursRequired}</p>

              </div>

            ))}

          </div>


          {/* ADD MACHINE SECTION */}

          <h2 className="add-machine-title">Rent Out Your Machine</h2>

          <div className="machine-add-form">

            <input
              name="name"
              placeholder="Machine Name"
              onChange={handleMachineChange}
            />

            <input
              name="category"
              placeholder="Category"
              onChange={handleMachineChange}
            />

            <input
              name="purpose"
              placeholder="Purpose"
              onChange={handleMachineChange}
            />

            <input
              name="capacityPerHour"
              placeholder="Capacity per hour"
              onChange={handleMachineChange}
            />

            <input
              name="rentPricePerHour"
              placeholder="Rent price per hour"
              onChange={handleMachineChange}
            />

            <input
              name="soilTypeSupported"
              placeholder="Soil Type"
              onChange={handleMachineChange}
            />

            <input
              name="district"
              placeholder="District"
              onChange={handleMachineChange}
            />

            <input
              name="state"
              placeholder="State"
              onChange={handleMachineChange}
            />

            <button onClick={handleAddMachine}>
              Add Machine For Rent
            </button>

          </div>

        </div>

      </div>

    </div>

  );
}

export default MachinesPage;