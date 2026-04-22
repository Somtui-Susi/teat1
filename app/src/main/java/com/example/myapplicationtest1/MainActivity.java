package com.example.myapplicationtest1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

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

        Note note1 = new Note();
        note1.title = "LAb3";
        note1.content = "Do and sent Lab3 befor due date";
        note1.createdDate = "22/04/2026";
        note1.getSummary();

        User user1 = new User();
        user1.name = "Phatipol Torsheep";
        user1.email = "wasinee678678@gmail.com";
        user1.gender = "man";
        user1.username = "Somtui";
        user1.password = "123456";
        user1.birthday = "27/04/2548";
        user1.createdAt = "22/04/2026";
        user1.updatedAt = "22/04/2026";
    }
}