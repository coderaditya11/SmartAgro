import { useState, useEffect } from "react";
import axios from "axios";
import "../styles/Organic.css";

export default function OrganicPage() {

  const [crop, setCrop] = useState("");
  const [fertilizers, setFertilizers] = useState([]);

  const [pest, setPest] = useState("");
  const [pestSolutions, setPestSolutions] = useState([]);

  const [guides, setGuides] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/organic/guides")
      .then(res => setGuides(res.data));
  }, []);

  const searchFertilizer = () => {
    axios.get(`http://localhost:8080/organic/fertilizers?crop=${crop}`)
      .then(res => setFertilizers(res.data));
  };

  const searchPest = () => {
    axios.get(`http://localhost:8080/organic/pest-control?pest=${pest}`)
      .then(res => setPestSolutions(res.data));
  };

  return (
    <div className="organic-container">

      {/* HERO */}
      <div className="organic-hero">
        <h1>Smart Organic Farming 🌿</h1>
      </div>

      {/* FERTILIZERS */}
      <div className="organic-section">
        <h2>🌿 Fertilizers</h2>

        <div className="organic-search">
          <input
            placeholder="Search crop..."
            value={crop}
            onChange={(e) => setCrop(e.target.value)}
          />
          <button onClick={searchFertilizer}>Search</button>
        </div>

        <div className="organic-grid">
          {fertilizers.map(f => (
            <div key={f.id} className="organic-card">
              <h3>{f.fertilizerName}</h3>
              <p>{f.description}</p>
            </div>
          ))}
        </div>
      </div>

      {/* PEST CONTROL */}
      <div className="organic-section">
        <h2>🐛 Pest Control</h2>

        <div className="organic-search">
          <input
            placeholder="Search pest..."
            value={pest}
            onChange={(e) => setPest(e.target.value)}
          />
          <button onClick={searchPest}>Search</button>
        </div>

        <div className="organic-grid">
          {pestSolutions.map(p => (
            <div key={p.id} className="organic-card">
              <h3>{p.pestName}</h3>
              <p>{p.solution}</p>
            </div>
          ))}
        </div>
      </div>

      {/* GUIDES */}
      <div className="organic-section">
        <h2>📚 Guides</h2>

        <div className="organic-grid">
          {guides.map(g => (
            <div key={g.id} className="organic-card">
              <h3>{g.title}</h3>
              <p>{g.description}</p>
            </div>
          ))}
        </div>
      </div>

      {/* CTA */}
      <div className="organic-cta">
        <h2>Start Organic Farming Today 🌱</h2>
        <button>Get Started</button>
      </div>


       {/* ORGANIC VIDEOS */}
<div className="organic-section">
  <h2>🎬 Organic Farming Videos</h2>

  <div className="organic-video-row">

    <div className="organic-video-card">
      <iframe
        src="https://www.youtube.com/embed/3Ww2TP_tU7o"
        title="Organic Farming Basics"
        allowFullScreen
      ></iframe>
      <p>Organic Farming Basics</p>
    </div>

    <div className="organic-video-card">
      <iframe
        src="https://www.youtube.com/embed/k7fR5qkKz7A"
        title="Drip Irrigation"
        allowFullScreen
      ></iframe>
      <p>Drip Irrigation Guide</p>
    </div>

    <div className="organic-video-card">
      <iframe
        src="https://www.youtube.com/embed/qhZpL2v0c3A"
        title="Smart Agriculture"
        allowFullScreen
      ></iframe>
      <p>Smart Agriculture</p>
    </div>

    <div className="organic-video-card">
      <iframe
        src="https://www.youtube.com/embed/4J6qR4hYk5Y"
        title="Modern Farming"
        allowFullScreen
      ></iframe>
      <p>Modern Organic Farming</p>
    </div>

    <div className="organic-video-card">
      <iframe
        src="https://www.youtube.com/embed/3Ww2TP_tU7o"
        title="Soil Health"
        allowFullScreen
      ></iframe>
      <p>Soil Health Tips</p>
    </div>

  </div>
</div>


    </div>
  );
}