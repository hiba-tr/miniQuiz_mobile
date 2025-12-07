package com.example.miniquiz;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    TextView tvQuestion, tvQuestionNumber;
    RadioGroup rgOptions;
    RadioButton rb1, rb2, rb3, rb4;
    Button btnNext;

    List<Question> allQuestions;
    List<Question> quizQuestions;

    int currentIndex = 0;
    int score = 0;
    int totalQuestions = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber);
        rgOptions = findViewById(R.id.rgOptions);
        rb1 = findViewById(R.id.rbOption1);
        rb2 = findViewById(R.id.rbOption2);
        rb3 = findViewById(R.id.rbOption3);
        rb4 = findViewById(R.id.rbOption4);
        btnNext = findViewById(R.id.btnNext);

        // nombre de questions choisi dans Activity Main
        totalQuestions = getIntent().getIntExtra("NUM_QUESTIONS", 5);

        loadAllQuestions();
        prepareQuizQuestions();

        showCurrentQuestion();

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int selectedId = rgOptions.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    return;
                }

                int selectedIndex = -1;
                if (selectedId == rb1.getId()) selectedIndex = 0;
                else if (selectedId == rb2.getId()) selectedIndex = 1;
                else if (selectedId == rb3.getId()) selectedIndex = 2;
                else if (selectedId == rb4.getId()) selectedIndex = 3;

                Question q = quizQuestions.get(currentIndex);
                boolean correct = (selectedIndex == q.getCorrectIndex());
                if (correct) score++;

                Toast.makeText(
                        QuizActivity.this,
                        correct ? "Correct !" : "Faux !",
                        Toast.LENGTH_SHORT
                ).show();

                btnNext.setEnabled(false);

                new android.os.Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        currentIndex++;
                        rgOptions.clearCheck();
                        btnNext.setEnabled(true);

                        if (currentIndex < quizQuestions.size()) {
                            showCurrentQuestion();
                        } else {
                            Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                            intent.putExtra("SCORE", score);
                            intent.putExtra("TOTAL", quizQuestions.size());
                            startActivity(intent);
                            finish();
                        }
                    }
                }, 1000);
            }
        });
    }

    private void showCurrentQuestion() {
        Question q = quizQuestions.get(currentIndex);
        tvQuestionNumber.setText("Question " + (currentIndex + 1) + " / " + quizQuestions.size());
        tvQuestion.setText(q.getQuestion());

        String[] opts = q.getOptions();
        rb1.setText(opts[0]);
        rb2.setText(opts[1]);
        rb3.setText(opts[2]);
        rb4.setText(opts[3]);
    }

    private void prepareQuizQuestions() {
        Collections.shuffle(allQuestions);
        quizQuestions = new ArrayList<>();

        for (int i = 0; i < Math.min(totalQuestions, allQuestions.size()); i++) {
            quizQuestions.add(allQuestions.get(i));
        }
    }

    private void loadAllQuestions() {
        allQuestions = new ArrayList<>();

        allQuestions.add(new Question("Android est basé sur quel noyau ?",
                new String[]{"Windows NT", "Linux", "MacOS", "Solaris"}, 1));

        allQuestions.add(new Question("Quel fichier contient la déclaration des activités ?",
                new String[]{"build.gradle", "AndroidManifest.xml", "MainActivity.java", "R.java"}, 1));

        allQuestions.add(new Question("Quel widget permet d'afficher du texte ?",
                new String[]{"EditText", "Button", "TextView", "ImageView"}, 2));

        allQuestions.add(new Question("La méthode appelée quand l'activité devient visible :",
                new String[]{"onCreate()", "onPause()", "onStart()", "onDestroy()"}, 2));

        allQuestions.add(new Question("Quel Layout permet d'empiler les vues l'une sur l'autre ?",
                new String[]{"LinearLayout", "FrameLayout", "TableLayout", "GridLayout"}, 1));

        allQuestions.add(new Question("Quel composant Android représente un écran ?",
                new String[]{"Service", "Activity", "ContentProvider", "BroadcastReceiver"}, 1));

        allQuestions.add(new Question("Quelle unité est recommandée pour la taille de police ?",
                new String[]{"px", "dp", "sp", "mm"}, 2));

        allQuestions.add(new Question("Quel objet permet de lancer une autre activité ?",
                new String[]{"Handler", "Intent", "Bundle", "Adapter"}, 1));

        allQuestions.add(new Question("Quel est le rôle d'un BroadcastReceiver ?",
                new String[]{"Gérer l'interface utilisateur", "Écouter des messages système", "Stocker des images", "Compiler l'appli"}, 1));

        allQuestions.add(new Question("Quel Layout est le plus flexible pour contraintes ?",
                new String[]{"LinearLayout", "RelativeLayout", "ConstraintLayout", "FrameLayout"}, 2));
    }
}
