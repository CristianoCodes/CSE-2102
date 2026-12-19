import React from 'react';
import { useNavigate } from 'react-router-dom';

import my_questions from '../model/basic_questions.json';
import { recordAnswer, getScore, getCount } from '../controller/quizController';

class Quiz extends React.Component {

    state = {
        answers: {}
    };

    selectAnswer = (questionId, isCorrect) => {
        this.setState((prev) => ({
            answers: recordAnswer(prev.answers, questionId, isCorrect)
        }));
    };

    handleSubmit = () => {
        const { answers } = this.state;
        this.props.navigate('/score', {
            state: { score: getScore(answers), count: getCount(answers) }
        });
    };

    render() {
        return (
            <div className="page">
                <h1>My Questions</h1>
                {my_questions.map((quest) => (
                    <div id={`question-${quest.id}`} key={quest.id}>
                        <h2>{quest["question"]}</h2>
                        {quest["answers"].map((ans) => (
                            <div id={`container-${quest.id}-${ans["answer-id"]}`} key={ans["answer-id"]}>
                                <label>
                                    <input id={`answer-${quest.id}-${ans["answer-id"]}`}
                                        type="radio"
                                        name={quest["id"]}
                                        onChange={() => this.selectAnswer(quest.id, ans["isCorrect"])}
                                        value={ans["isCorrect"]} />
                                    {ans["answer"]}
                                </label>
                                <br />
                            </div>
                        ))}
                    </div>
                ))}
                <br />
                <button id="done-button" onClick={this.handleSubmit}>
                    Done
                </button>
            </div>
        );
    }
}

export default function QuizWithNavigate(props) {
    const navigate = useNavigate();
    return <Quiz {...props} navigate={navigate} />;
}