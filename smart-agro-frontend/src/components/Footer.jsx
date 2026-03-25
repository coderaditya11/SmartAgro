import "../styles/Footer.css";
import { FaFacebook, FaTwitter, FaInstagram, FaLinkedin } from "react-icons/fa";

function Footer() {
  return (
    <footer className="footer">

      <div className="footer-container">

        {/* ABOUT */}
        <div className="footer-section">
          <h3>🌾 Smart Agro</h3>
          <p>
            Helping farmers make better decisions with real-time data,
            market insights, and smart recommendations.
          </p>
        </div>

        {/* QUICK LINKS */}
        <div className="footer-section">
          <h4>Quick Links</h4>
          <ul>
            <li>Dashboard</li>
            <li>Mandi Prices</li>
            <li>Weather</li>
            <li>Crop Recommendation</li>
          </ul>
        </div>

        {/* CONTACT */}
        <div className="footer-section">
          <h4>Contact</h4>
          <p>📍 Prayagraj, India</p>
          <p>📧 support@smartagro.com</p>
          <p>📞 +91 98765 43210</p>
        </div>

        {/* SOCIAL */}
        <div className="footer-section">
          <h4>Follow Us</h4>
          <div className="social-icons">
            <FaFacebook />
            <FaTwitter />
            <FaInstagram />
            <FaLinkedin />
          </div>
        </div>

      </div>

      {/* BOTTOM */}
      <div className="footer-bottom">
        <p>© 2026 Smart Agro. All rights reserved.</p>
      </div>

    </footer>
  );
}

export default Footer;