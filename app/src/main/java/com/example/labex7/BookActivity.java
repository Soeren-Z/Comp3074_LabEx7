package com.example.labex7;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BookActivity extends AppCompatActivity {

    private EditText title;
    private EditText author;
    private EditText genre;
    private EditText year;
    private DBHelper DBHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        title = findViewById(R.id.title);
        author = findViewById(R.id.author);
        genre = findViewById(R.id.genre);
        year = findViewById(R.id.year);
        DBHelper = new DBHelper(this);
    }
    public void addBook(View view) {
        String inputTitle = title.getText().toString().trim();
        String inputAuthor = author.getText().toString().trim();
        String inputGenre = genre.getText().toString().trim();
        int inputYear = Integer.parseInt(year.getText().toString().trim());
        DBHelper.insertBook(inputTitle, inputAuthor, inputGenre, inputYear);
    }
}