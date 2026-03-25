import Navbar from "../components/Navbar";
import Sidebar from "../components/FarmerSidebar";
import DashboardCard from "../components/FarmerDashboardCard";
import "../styles/FarmerDashboard.css";
import Footer from "../components/Footer";

function FarmerDashboard() {
  return (
    <div className="dashboard">

      <Navbar />

      <div className="dashboard-body">

        <Sidebar />

        <div className="dashboard-content">

          {/* QUICK ACTION CARDS */}
          <div className="cards">

            <DashboardCard title="Crops Recommendation" route="/crop-recommendation"
/>
            <DashboardCard title="Machines"  route="/machines"/>
            <DashboardCard title="Mandi Prices" route="mandi-prices" />
            <DashboardCard title="Weather Forecast" route="/weather" />
            <DashboardCard title="Hire Labour" route="/labour" />
            <DashboardCard title="Organic Dashboard" route="/organic"/>

          </div>


          {/* ANALYTICS SECTION */}
          <div className="analytics-section">

            <h2 className="analytics-title">Farm Analytics</h2>

            <div className="charts">

              <div className="chart">Mandi Prices Frequency Chart</div>

              <div className="chart-row">
                <div className="chart circle">Crops Distribution</div>
                <div className="chart">Crops Frequency Data Flow</div>
              </div>

              <div className="chart">Weather Chart</div>

            </div>

          </div>


          {/* FARMING VIDEOS SECTION */}
          <div className="video-section">

            <h2 className="video-title">Smart Farming Videos</h2>

            <div className="video-row">

              <div className="video-card">
                <iframe
                  src="https://www.youtube.com/embed/4J6qR4hYk5Y?mute=1&autoplay=1"
                  title="Modern Farming"
                  allow="autoplay"
                ></iframe>
              </div>

              <div className="video-card">
                <iframe
                  src="https://www.youtube.com/embed/3Ww2TP_tU7o?mute=1&autoplay=1"
                  title="Organic Farming"
                  allow="autoplay"
                ></iframe>
              </div>

              <div className="video-card">
                <iframe
                  src="https://www.youtube.com/embed/k7fR5qkKz7A?mute=1&autoplay=1"
                  title="Drip Irrigation"
                  allow="autoplay"
                ></iframe>
              </div>

              <div className="video-card">
                <iframe
                  src="https://www.youtube.com/embed/qhZpL2v0c3A?mute=1&autoplay=1"
                  title="Smart Agriculture"
                  allow="autoplay"
                ></iframe>
              </div>

            </div>

          </div>

          {/* AGRICULTURAL NEWS SECTION */}

<div className="news-section">

  <h2 className="news-title">Agricultural News & Updates</h2>

  <div className="news-grid">

    <div className="news-card">
      <h3>Government Announces New Irrigation Subsidy</h3>
      <p>
        Farmers can now receive financial assistance for installing
        drip irrigation systems under new agricultural schemes.
      </p>
      <button>Read More</button>
    </div>

    <div className="news-card">
      <h3>AI-Based Farming Techniques Growing</h3>
      <p>
        Modern farmers are adopting AI and precision farming tools
        to increase crop yield and reduce resource wastage.
      </p>
      <button>Read More</button>
    </div>

    <div className="news-card">
      <h3>Organic Farming Demand Increasing</h3>
      <p>
        Global demand for organic crops is rising as consumers
        prefer healthier and chemical-free food products.
      </p>
      <button>Read More</button>
    </div>

  </div>

</div>

{/* GOVERNMENT SCHEMES SECTION */}

<div className="schemes-section">

  <h2 className="schemes-title">Government Schemes for Farmers</h2>

  <div className="schemes-grid">

    <div className="scheme-card">
      <h3>PM-Kisan Scheme</h3>
      <p>
        Provides income support of ₹6000 per year to small and
        marginal farmers in three installments.
      </p>
      <button>Learn More</button>
    </div>

    <div className="scheme-card">
      <h3>Pradhan Mantri Fasal Bima Yojana</h3>
      <p>
        Crop insurance scheme that protects farmers against
        crop failure due to natural calamities.
      </p>
      <button>Learn More</button>
    </div>

    <div className="scheme-card">
      <h3>Solar Pump Scheme</h3>
      <p>
        Government provides subsidies for solar-powered
        irrigation pumps to reduce electricity costs.
      </p>
      <button>Learn More</button>
    </div>

    <div className="scheme-card">
      <h3>Fertilizer Subsidy</h3>
      <p>
        Subsidized fertilizers provided to farmers to ensure
        affordable crop production inputs.
      </p>
      <button>Learn More</button>
    </div>

  </div>

</div>

        </div>

      </div>


      {/* ALERTS + PROFIT SECTION */}

<div className="insights-section">

  {/* ALERTS */}
  <div className="alerts-card">
    <h2>🔔 Alerts</h2>

    <ul>
      <li>📈 Wheat price increased by 10% in your area</li>
      <li>🌧 Heavy rain expected tomorrow</li>
      <li>📢 New government subsidy announced</li>
    </ul>
  </div>


  {/* PROFIT SNAPSHOT */}
  <div className="profit-card">
    <h2>💰 Profit Snapshot</h2>

    <p><strong>Crop:</strong> Wheat</p>
    <p><strong>Selling Price:</strong> ₹2450</p>
    <p><strong>Cost:</strong> ₹1800</p>

    <h3>Estimated Profit: ₹650</h3>
  </div>

</div>

<Footer />
    </div>
  );
}

export default FarmerDashboard;