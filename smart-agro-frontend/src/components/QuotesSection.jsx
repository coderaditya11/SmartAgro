import "../styles/quotes.css";

function QuotesSection() {
  return (
    <section className="quotes-wrapper">

      <div className="quotes-container">

        <div className="quote-box">
          <p className="quote-text">
            “Agriculture is our wisest pursuit, because it will in the end contribute most to real wealth, good morals, and happiness.”
          </p>
          <p className="quote-author">— Thomas Jefferson</p>
        </div>

        <div className="quote-box">
          <p className="quote-text">
            “The farmer has to be an optimist or he wouldn’t still be a farmer.”
          </p>
          <p className="quote-author">— Will Rogers</p>
        </div>

      </div>

    </section>
  );
}

export default QuotesSection;