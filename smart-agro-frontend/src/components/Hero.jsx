import { useNavigate } from "react-router-dom"
import "../styles/hero.css"

function Hero(){

  const navigate = useNavigate()

  return(

    <div className="hero">

        <div className="hero-content">

            <div className="hero-text">

                <h1>Smart Agriculture Platform</h1>

                <p>Helping farmers grow better with technology</p>

                <button
                className="get-started"
                onClick={() => navigate("/login")}
                >
                    Get Started
                </button>

            </div>

        </div>

    </div>

  )

}

export default Hero