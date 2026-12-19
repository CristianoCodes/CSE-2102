import my_questions from '../model/basic_questions.json';

import { useLocation, useNavigate } from 'react-router-dom';

function Score() {
  const location = useLocation();
  const navigate = useNavigate();
  const score = location.state?.score ?? 0;

  return (
    <div className="page">
      <h1>Quiz Results</h1>
      <p>Total score: {score}/{my_questions.length}</p>
      <button onClick={() => navigate('/')}>Try again</button>
    </div>
  );
}

export default Score;