import { useState, useEffect } from "react";
import axios from "axios";
import "../styles/cropRecommendation.css";

function CropRecommendation() {

  const [form, setForm] = useState({
    soilType: "",
    lat: "",
    lon: "",
    ph: "",
    season: ""
  });

  const [results, setResults] = useState([]);

  const [loading, setLoading] = useState(false);

  // AUTO DETECT LOCATION
  useEffect(() => {

    if (navigator.geolocation) {

      navigator.geolocation.getCurrentPosition((position) => {

        setForm(prev => ({
          ...prev,
          lat: position.coords.latitude,
          lon: position.coords.longitude
        }));

      });

    }

  }, []);


  const handleChange = (e) => {

    setForm({
      ...form,
      [e.target.name]: e.target.value
    });

  };


  const handleSubmit = async (e) => {

    e.preventDefault();

    setLoading(true);

    try {

      const response = await axios.post(
        "http://localhost:8080/api/crops/recommend",
        form
      );

      setResults(response.data);

    } catch (error) {

      console.error("Error fetching crops:", error);

    }

    setLoading(false);

  };


  return (

    <div className="crop-page">

      <h2 className="page-title">Crop Recommendation</h2>

      {/* FORM */}

      <form className="crop-form" onSubmit={handleSubmit}>

        <input
          type="text"
          name="soilType"
          placeholder="Soil Type (Loamy, Sandy etc)"
          value={form.soilType}
          onChange={handleChange}
          required
        />

        <input
          type="number"
          name="lat"
          value={form.lat}
          placeholder="Latitude"
          readOnly
        />

        <input
          type="number"
          name="lon"
          value={form.lon}
          placeholder="Longitude"
          readOnly
        />

        <input
          type="number"
          name="ph"
          step="0.1"
          placeholder="Soil pH (Example 6.5)"
          value={form.ph}
          onChange={handleChange}
          required
        />

        <select
          name="season"
          value={form.season}
          onChange={handleChange}
          required
        >

          <option value="">Select Season</option>
          <option value="Kharif">Kharif</option>
          <option value="Rabi">Rabi</option>
          <option value="Zaid">Zaid</option>

        </select>

        <button type="submit">

          {loading ? "Checking..." : "Get Recommendations"}

        </button>

      </form>


      {/* RESULTS */}

      <div className="crop-results">

        {results.length === 0 ? (

          <p className="no-result">No recommendations yet</p>

        ) : (

          results.map((crop, index) => (

            <div key={index} className="crop-card">

              <h3>{crop.cropName}</h3>

              <div className="score-bar">

                <div
                  className="score-fill"
                  style={{ width: `${crop.score}%` }}
                ></div>

              </div>

              <p>Suitability Score: {crop.score}%</p>

            </div>

          ))

        )}

      </div>

    </div>

  );

}

export default CropRecommendation;