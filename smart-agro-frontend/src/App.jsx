import { BrowserRouter, Routes, Route } from "react-router-dom"
import FarmerDashboard from "./pages/FarmerDashboards";
import LandingPage from "./pages/LandingPage"
import Login from "./pages/Login"
import Register from "./pages/Register";
import CropRecommendation from "./pages/CropRecommendation";
import MachinesPage from "./pages/MachinesPage";
import HireLabourPage from "./pages/HireLabourPage";
import OrganicPage from "./pages/OrganicPage";

function App() {

  return (
    <BrowserRouter>

      <Routes>

        <Route path="/" element={<LandingPage />} />

        <Route path="/login" element={<Login />} />

        <Route path="/register" element={<Register />} />

        <Route path="/farmer-dashboard" element={<FarmerDashboard />} />

        <Route path="/crop-recommendation" element={<CropRecommendation />} />

        <Route path="/machines" element={<MachinesPage />} />

        <Route path="/labour" element={<HireLabourPage />} />

        <Route path="/organic" element={<OrganicPage/>} />
      </Routes>

    </BrowserRouter>
  );
}

export default App