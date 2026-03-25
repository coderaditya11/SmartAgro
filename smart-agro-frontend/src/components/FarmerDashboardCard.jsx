import { useNavigate } from "react-router-dom";
import "../styles/FarmerDashboardCard.css";

function DashboardCard({ title, route }) {

  const navigate = useNavigate();

  return (

    <div
      className="dashboard-card"
      onClick={() => navigate(route)}
    >
      <h3>{title}</h3>
    </div>

  );

}

export default DashboardCard;