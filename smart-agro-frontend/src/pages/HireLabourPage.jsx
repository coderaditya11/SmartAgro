import { useState } from "react";
import Navbar from "../components/Navbar";
import Sidebar from "../components/FarmerSidebar";
import axios from "axios";
import "../styles/HireLabour.css";

function HireLabourPage() {

  const [filters, setFilters] = useState({
    skill: "",
    village: "",
    workersNeeded: "",
    landSize: "",
    purpose: ""
  });

  const [labours, setLabours] = useState([]);
  const [selectedLabour, setSelectedLabour] = useState(null);
  const [days, setDays] = useState(1);
  const [date, setDate] = useState("");

  // 🔍 SEARCH API
  const handleSearch = async () => {
    try {
      const payload = {
        skill: filters.skill || null,
        village: filters.village || null,
        workersNeeded: Number(filters.workersNeeded) || 0,
        landSize: Number(filters.landSize) || 0,
        purpose: filters.purpose || null
      };

      console.log("Payload:", payload);

      const res = await axios.post(
        "http://localhost:8080/labour/search",
        payload
      );

      setLabours(res.data);

    } catch (err) {
      console.error(err);
      alert("Error fetching labour");
    }
  };

  // 🚜 HIRE API
  const handleHire = async () => {
    try {
      const farmerId = 1; // temp

      await axios.post(`http://localhost:8080/hire/${farmerId}`, {
        labourId: selectedLabour.id,
        days: Number(days),
        startDate: date
      });

      alert("Hire request sent!");
      setSelectedLabour(null);

    } catch (err) {
      console.error(err);
      alert("Error hiring labour");
    }
  };

  return (
    <div className="dashboard">

      <Navbar />

      <div className="dashboard-body">

        <Sidebar />

        <div className="dashboard-content">

          <h2>Hire Labour</h2>

          {/* 🔍 SEARCH FORM */}
          <div className="search-box">

            <input
              placeholder="Skill (Ploughing, Harvesting)"
              onChange={(e) =>
                setFilters({ ...filters, skill: e.target.value })
              }
            />

            <input
              placeholder="Village"
              onChange={(e) =>
                setFilters({ ...filters, village: e.target.value })
              }
            />

            <input
              type="number"
              placeholder="Workers Needed"
              onChange={(e) =>
                setFilters({ ...filters, workersNeeded: e.target.value })
              }
            />

            <input
              type="number"
              placeholder="Land Size (acres)"
              onChange={(e) =>
                setFilters({ ...filters, landSize: e.target.value })
              }
            />

            <input
              placeholder="Purpose (e.g. Harvesting)"
              onChange={(e) =>
                setFilters({ ...filters, purpose: e.target.value })
              }
            />

            <button onClick={handleSearch}>Search</button>

          </div>

          {/* 📋 LABOUR LIST */}
          <div className="labour-grid">

            {labours.length === 0 && (
              <p>No labour found</p>
            )}

            {labours.map((labour) => (
              <div key={labour.id} className="labour-card">

                <h3>{labour.name}</h3>
                <p><b>Skill:</b> {labour.skill}</p>
                <p><b>Wage:</b> ₹{labour.dailyWage}/day</p>
                <p>
                  <b>Status:</b>{" "}
                  {labour.available ? "Available" : "Busy"}
                </p>

                <button
                  disabled={!labour.available}
                  onClick={() => setSelectedLabour(labour)}
                >
                  Hire
                </button>

              </div>
            ))}

          </div>

          {/* 🧾 HIRE MODAL */}
          {selectedLabour && (
            <div className="modal-overlay">

              <div className="modal">

                <h3>Hire {selectedLabour.name}</h3>

                <input
                  type="number"
                  value={days}
                  onChange={(e) => setDays(Number(e.target.value))}
                  placeholder="Days"
                />

                <input
                  type="date"
                  onChange={(e) => setDate(e.target.value)}
                />

                <p>
                  Total Cost: ₹{days * selectedLabour.dailyWage}
                </p>

                <button onClick={handleHire}>Confirm</button>
                <button onClick={() => setSelectedLabour(null)}>
                  Cancel
                </button>

              </div>

            </div>
          )}

        </div>

      </div>
    </div>
  );
}

export default HireLabourPage;