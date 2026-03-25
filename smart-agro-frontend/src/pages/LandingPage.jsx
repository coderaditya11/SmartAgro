import Navbar from "../components/Navbar"
import Hero from "../components/Hero"
import QuotesSection from "../components/QuotesSection";

function LandingPage(){

    return(
        <>
            <Navbar/>
            <Hero/>
            <QuotesSection /> {/* 👈 NEW SECTION */}

        </>
    )

}

export default LandingPage