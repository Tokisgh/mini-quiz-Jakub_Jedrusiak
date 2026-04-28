package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView questionTextView, resultTextView;
    private Button startQuizButton, resetQuizButton;
    private Button optionAButton, optionBButton, optionCButton;

    private List<Question> allQuestions;
    private List<Question> selectedQuestions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI elements
        questionTextView = findViewById(R.id.questionTextView);
        resultTextView = findViewById(R.id.resultTextView);
        startQuizButton = findViewById(R.id.startQuizButton);
        resetQuizButton = findViewById(R.id.resetQuizButton);
        optionAButton = findViewById(R.id.optionAButton);
        optionBButton = findViewById(R.id.optionBButton);
        optionCButton = findViewById(R.id.optionCButton);

        // Initialize questions
        initQuestions();

        startQuizButton.setOnClickListener(v -> startQuiz());
        resetQuizButton.setOnClickListener(v -> resetQuiz());

        View.OnClickListener answerClickListener = v -> {
            Button clickedButton = (Button) v;
            checkAnswer(clickedButton.getText().toString());
        };

        optionAButton.setOnClickListener(answerClickListener);
        optionBButton.setOnClickListener(answerClickListener);
        optionCButton.setOnClickListener(answerClickListener);
    }

    private void initQuestions() {
        allQuestions = new ArrayList<>();
        allQuestions.add(new Question("Która marka produkuje model 911?", "Porsche", "Ferrari", "BMW", "Porsche"));
        allQuestions.add(new Question("Z którego kraju pochodzi marka Toyota?", "Chiny", "Japonia", "Korea Południowa", "Japonia"));
        allQuestions.add(new Question("Co oznacza skrót 'SUV'?", "Sport Utility Vehicle", "Super Urban Vehicle", "Simple Utility Van", "Sport Utility Vehicle"));
        allQuestions.add(new Question("Który samochód jest uznawany za pierwszy seryjnie produkowany?", "Ford Model T", "Fiat 500", "VW Garbus", "Ford Model T"));
        allQuestions.add(new Question("Jaką nazwę nosi luksusowa marka należąca do Nissana?", "Lexus", "Infiniti", "Acura", "Infiniti"));
        allQuestions.add(new Question("Który silnik ma układ cylindrów w kształcie litery V?", "Rzędowy", "Widlasty", "Boxer", "Widlasty"));
        allQuestions.add(new Question("Ile kół ma standardowy samochód osobowy?", "2", "4", "6", "4"));
        allQuestions.add(new Question("Która marka ma w logo cztery pierścienie?", "Mercedes", "Audi", "Opel", "Audi"));
        allQuestions.add(new Question("Jak nazywa się słynny tor wyścigowy w Niemczech?", "Monza", "Nürburgring", "Silverstone", "Nürburgring"));
        allQuestions.add(new Question("Jaki napęd ma skrót 'AWD'?", "Na przednie koła", "Na tylne koła", "Na wszystkie koła", "Na wszystkie koła"));
    }

    private void startQuiz() {
        score = 0;
        currentQuestionIndex = 0;
        updateScoreText();

        // Shuffle and pick 5 questions
        Collections.shuffle(allQuestions);
        selectedQuestions = new ArrayList<>(allQuestions.subList(0, 5));

        // UI visibility
        startQuizButton.setVisibility(View.GONE);
        questionTextView.setVisibility(View.VISIBLE);
        optionAButton.setVisibility(View.VISIBLE);
        optionBButton.setVisibility(View.VISIBLE);
        optionCButton.setVisibility(View.VISIBLE);

        displayQuestion();
    }

    private void displayQuestion() {
        if (currentQuestionIndex < selectedQuestions.size()) {
            Question currentQuestion = selectedQuestions.get(currentQuestionIndex);
            questionTextView.setText(currentQuestion.getQuestionText());
            optionAButton.setText(currentQuestion.getOptionA());
            optionBButton.setText(currentQuestion.getOptionB());
            optionCButton.setText(currentQuestion.getOptionC());
        } else {
            finishQuiz();
        }
    }

    private void checkAnswer(String selectedAnswer) {
        Question currentQuestion = selectedQuestions.get(currentQuestionIndex);
        if (selectedAnswer.equals(currentQuestion.getCorrectAnswer())) {
            score++;
        }
        updateScoreText();
        currentQuestionIndex++;
        displayQuestion();
    }

    private void finishQuiz() {
        Toast.makeText(this, "Koniec quizu! Twój wynik: " + score + " / 5", Toast.LENGTH_LONG).show();
        
        // Hide quiz elements
        questionTextView.setVisibility(View.GONE);
        optionAButton.setVisibility(View.GONE);
        optionBButton.setVisibility(View.GONE);
        optionCButton.setVisibility(View.GONE);
        
        // Show start button to allow restarting
        startQuizButton.setVisibility(View.VISIBLE);
    }

    private void resetQuiz() {
        score = 0;
        currentQuestionIndex = 0;
        updateScoreText();
        
        // Return to initial state
        startQuizButton.setVisibility(View.VISIBLE);
        questionTextView.setVisibility(View.GONE);
        optionAButton.setVisibility(View.GONE);
        optionBButton.setVisibility(View.GONE);
        optionCButton.setVisibility(View.GONE);
    }

    private void updateScoreText() {
        resultTextView.setText("Wynik: " + score);
    }
}
