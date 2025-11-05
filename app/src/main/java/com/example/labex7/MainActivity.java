package com.example.labex7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private DBHelper DBHelper;
    private Button addBook;
    private ListView bookList;
    private BookAdapter adapter;
    private ArrayList<Book> books;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        DBHelper = new DBHelper(this);
        addBook = findViewById(R.id.addBook);
        bookList = findViewById(R.id.bookList);

        loadBooks();
    }
    public void addBook(View view) {
        Intent intent = new Intent(this, BookActivity.class);
        startActivity(intent);
    }
    private void loadBooks() {
        books = DBHelper.getAllBooks();
        if(adapter == null) {
            adapter = new BookAdapter(this, books);
            bookList.setAdapter(adapter);
        } else {
            adapter.clear();
            adapter.addAll(books);
            adapter.notifyDataSetChanged();
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        loadBooks();
    }
}